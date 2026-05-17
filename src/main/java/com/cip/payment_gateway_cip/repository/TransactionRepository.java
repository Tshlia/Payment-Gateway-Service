package com.cip.payment_gateway_cip.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cip.payment_gateway_cip.entity.Transaction;

public interface TransactionRepository
        extends JpaRepository<Transaction, UUID> {
}