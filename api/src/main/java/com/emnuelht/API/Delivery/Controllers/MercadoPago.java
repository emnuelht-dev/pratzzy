package com.emnuelht.API.Delivery.Controllers;

import com.emnuelht.API.Delivery.Models.Request.CardPaymentRequest;
import com.emnuelht.API.Delivery.Models.Request.PixPaymentRequest;
import com.emnuelht.API.Delivery.Models.Response.CardPaymentResponse;
import com.emnuelht.API.Delivery.Models.Response.PixPaymentResponse;
import com.emnuelht.API.Delivery.Services.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payment")
public class MercadoPago {
    @Autowired
    private PaymentService paymentService;

    @PostMapping("/pix")
    public ResponseEntity<PixPaymentResponse> createPixPayment(@RequestBody PixPaymentRequest request) {
        return ResponseEntity.ok(paymentService.createPixPayment(request));
    }

    @PostMapping("/card")
    public CardPaymentResponse payWithCard(@RequestBody CardPaymentRequest request) {
        return paymentService.createCardPayment(request);
    }
}
