package com.swarnabha.payflow.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.swarnabha.payflow.domain.Account;
import com.swarnabha.payflow.repository.AccountRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accounts;

    @Transactional
    public Account create(Long merchantId, String currency) {
        Account a = new Account();
        a.setMerchantId(merchantId);
        a.setCurrency(currency);
        a.setStatus("ACTIVE");
        return accounts.save(a);
    }

    @Transactional(readOnly = true)
    public Account get(Long merchantId, Long accountId) {
        return accounts.findByIdAndMerchantId(accountId, merchantId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found"));
    }
}