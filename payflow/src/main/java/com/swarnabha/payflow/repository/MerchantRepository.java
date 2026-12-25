package com.swarnabha.payflow.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.swarnabha.payflow.domain.Merchant;

public interface MerchantRepository extends JpaRepository<Merchant, Long> {

    Optional<Merchant> findByApiKeyHash(String apiKeyHash);
}
