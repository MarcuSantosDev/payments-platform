package com.paymentsplatform.api.controller;

import com.paymentsplatform.api.dto.PaymentRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {
    @PostMapping
    public ResponseEntity<?> createPayment(

            @RequestHeader("Idempotency-Key")
            @NotBlank(message = "Idempotency-Key is required")
            @Size(max = 100, message = "Idempotency-Key must have at most 100 characters")
            String idempotencyKey,

            @Valid @RequestBody PaymentRequest request

    ) {
        // Chamar application service
    }
}
