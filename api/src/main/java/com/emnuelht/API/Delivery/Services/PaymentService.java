package com.emnuelht.API.Delivery.Services;

import com.emnuelht.API.Delivery.Models.Request.CardPaymentRequest;
import com.emnuelht.API.Delivery.Models.Request.PixPaymentRequest;
import com.emnuelht.API.Delivery.Models.Response.CardPaymentResponse;
import com.emnuelht.API.Delivery.Models.Response.PixPaymentResponse;
import com.mercadopago.MercadoPagoConfig;
import com.mercadopago.client.common.IdentificationRequest;
import com.mercadopago.client.payment.PaymentClient;
import com.mercadopago.client.payment.PaymentCreateRequest;
import com.mercadopago.client.payment.PaymentPayerRequest;
import com.mercadopago.exceptions.MPApiException;
import com.mercadopago.resources.payment.Payment;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;

@Service
public class PaymentService {
    @Value("${mercado-pago.access-token}")
    private String accessToken;

    @PostConstruct
    public void init() {
        MercadoPagoConfig.setAccessToken("...");
    }

    public PixPaymentResponse createPixPayment(PixPaymentRequest req) {
        try {
            PaymentClient client = new PaymentClient();

            PaymentPayerRequest payer = PaymentPayerRequest.builder()
                    .email(req.getEmail())
                    .firstName(req.getFirstName())
                    .lastName(req.getLastName())
                    .identification(
                            IdentificationRequest.builder()
                                    .type("CPF")
                                    .number(req.getCpf())
                                    .build()
                    )
                    .build();

            PaymentCreateRequest request = PaymentCreateRequest.builder()
                    .transactionAmount(req.getAmount())
                    .description(req.getDescription())
                    .paymentMethodId("pix")
                    .payer(payer)
                    .build();

            Payment payment = client.create(request);

            return new PixPaymentResponse(
                    payment.getId(),
                    payment.getStatus(),
                    payment.getPointOfInteraction().getTransactionData().getQrCode(),
                    payment.getPointOfInteraction().getTransactionData().getQrCodeBase64()
            );
        } catch (MPApiException e) {
            throw new RuntimeException("Erro da API do Mercado Pago: " + e.getApiResponse().getContent());
        } catch (Exception e) {
            throw new RuntimeException("Erro interno: " + e.getMessage());
        }
    }

    public CardPaymentResponse createCardPayment(CardPaymentRequest req) {
        try {
            PaymentClient client = new PaymentClient();

            PaymentPayerRequest payer = PaymentPayerRequest.builder()
                    .email(req.getEmail())
                    .firstName(req.getFirstName())
                    .lastName(req.getLastName())
                    .identification(
                            IdentificationRequest.builder()
                                    .type(req.getType())
                                    .number(req.getNumber())
                                    .build()
                    )
                    .build();

            PaymentCreateRequest request = PaymentCreateRequest.builder()
                    .transactionAmount(req.getTransactionAmount())
                    .token(req.getToken())
                    .description(req.getDescription())
                    .installments(req.getInstallments())
                    .paymentMethodId(req.getPaymentMethodId())
                    .payer(payer)
                    .statementDescriptor("asd")
                    .build();

            Payment payment = client.create(request);

            return new CardPaymentResponse(
                    payment.getId(),
                    payment.getStatus(),
                    payment.getStatusDetail()
            );

        } catch (MPApiException e) {
            throw new RuntimeException("Erro da API do Mercado Pago: " + e.getApiResponse().getContent());
        } catch (Exception e) {
            throw new RuntimeException("Erro interno: " + e.getMessage());
        }
    }
}
