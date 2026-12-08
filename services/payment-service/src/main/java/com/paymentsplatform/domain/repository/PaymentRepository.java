package com.paymentsplatform.domain.repository;

import com.paymentsplatform.domain.model.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PaymentRepository extends JpaRepository<PaymentEntity, UUID> {

}