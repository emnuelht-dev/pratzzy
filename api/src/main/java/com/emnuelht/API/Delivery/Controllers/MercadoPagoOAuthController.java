package com.emnuelht.API.Delivery.Controllers;

import com.emnuelht.API.Delivery.Services.OAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.servlet.view.RedirectView;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@RestController
public class MercadoPagoOAuthController {
    @Autowired
    private OAuthService oauthService;
    @Value("${mercado-pago.redirect-uri}")
    private String redirectUri;
    @Value("${mercado-pago.client-id}")
    private String mp_client_id;
    @Value("${mercado-pago.client-secret}")
    private String mp_client_secret;

    @GetMapping("/oauth/callback")
    public RedirectView callback(@RequestParam(required = false) String code,
                                 @RequestParam(required = false) String error,
                                 @RequestParam(required = false) String state) throws Exception {
        String frontendUrl = "http://localhost:5173/oauth-result";

        System.out.println("Callback invoked");
        System.out.println("Code: " + code);
        System.out.println("Error: " + error);
        System.out.println("State: " + state);

        if (error != null) {
            System.out.println("Error received: " + error);
            return new RedirectView(frontendUrl + "?error=" + error);
        }

        if (code != null) {
            HttpClient client = HttpClient.newHttpClient();
            String body = "grant_type=authorization_code"
                    + "&client_id=" + mp_client_id
                    + "&client_secret=" + mp_client_secret
                    + "&code=" + code
                    + "&redirect_uri=" + redirectUri;

            System.out.println("Request body: " + body);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.mercadopago.com/oauth/token"))
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .POST(HttpRequest.BodyPublishers.ofString(body))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("Response status: " + response.statusCode());
            System.out.println("Response body: " + response.body());

            ObjectMapper mapper = new ObjectMapper();
            JsonNode json = mapper.readTree(response.body());

            if (json.has("refresh_token") && json.has("user_id")) {
                String refreshToken = json.get("refresh_token").asText();
                String userId = json.get("user_id").asText();


                System.out.println("Refresh token: " + refreshToken);
                System.out.println("User ID: " + userId);

                if (state != null) {
                    System.out.println("State received: " + state);
                    // Exemplo: associar o state (ID do usuário local) ao userId do Mercado Pago
                    oauthService.saveRefreshToken(state, userId, refreshToken);
                }

                return new RedirectView(frontendUrl + "?success=true");
            } else {
                System.out.println("Invalid response from Mercado Pago API");
                return new RedirectView(frontendUrl + "?error=invalid_response");
            }
        }

        System.out.println("No code provided");
        return new RedirectView(frontendUrl + "?error=no_code");
    }
}
