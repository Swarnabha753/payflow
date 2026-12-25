package com.swarnabha.payflow.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.swarnabha.payflow.domain.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByIdAndMerchantId(Long id, Long merchantId);
}
