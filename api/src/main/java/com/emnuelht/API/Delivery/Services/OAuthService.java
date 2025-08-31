package com.emnuelht.API.Delivery.Services;

import com.emnuelht.API.Delivery.Configuration.AESUtil;
import com.emnuelht.API.Delivery.Entity.MercadoPagoUserTokenEntity;
import com.emnuelht.API.Delivery.Entity.UsersEntity;
import com.emnuelht.API.Delivery.Repository.MercadoPagoUserTokenRepository;
import com.emnuelht.API.Delivery.Repository.UsersRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class OAuthService {
    @Value("${mercado-pago.client-id}")
    private String clientId;

    @Value("${mercado-pago.client-secret}")
    private String clientSecret;

    @Value("${aes.secret}")
    private String secretKey;

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private MercadoPagoUserTokenRepository tokenRepository;

    // Salva refresh token criptografado
    public void saveRefreshToken(String state, String userId, String refreshToken) throws Exception {
        String encrypted = AESUtil.encrypt(refreshToken, secretKey);
        MercadoPagoUserTokenEntity token = new MercadoPagoUserTokenEntity();
        UsersEntity user = usersRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o ID: " + userId));
        token.setUser(user);
        token.setEncryptedRefreshToken(encrypted);
        tokenRepository.save(token);
    }

    // Gera access token do usuário em memória
    public String getUserAccessToken(String userId) throws Exception {
        MercadoPagoUserTokenEntity token = tokenRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Token não encontrado"));

        String refreshToken = AESUtil.decrypt(token.getEncryptedRefreshToken(), secretKey);

        HttpClient client = HttpClient.newHttpClient();
        String body = "grant_type=refresh_token"
                + "&client_id=" + clientId
                + "&client_secret=" + clientSecret
                + "&refresh_token=" + refreshToken;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.mercadopago.com/oauth/token"))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        ObjectMapper mapper = new ObjectMapper();
        JsonNode json = mapper.readTree(response.body());

        // Valida a resposta da API
        if (json.has("access_token") && json.has("refresh_token")) {
            String newAccessToken = json.get("access_token").asText();
            String newRefreshToken = json.get("refresh_token").asText();

            // Atualiza o refresh token no banco de dados
            token.setEncryptedRefreshToken(AESUtil.encrypt(newRefreshToken, secretKey));
            tokenRepository.save(token);

            System.out.println("Novo access token: " + newAccessToken);
            System.out.println("Novo refresh token: " + newRefreshToken);

            return newAccessToken;
        } else {
            System.out.println("Resposta inválida da API do Mercado Pago: " + response.body());
            throw new RuntimeException("Erro ao atualizar o access token");
        }
    }
}
