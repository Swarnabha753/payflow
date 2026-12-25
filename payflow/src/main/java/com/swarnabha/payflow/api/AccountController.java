package com.swarnabha.payflow.api;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.swarnabha.payflow.domain.Account;
import com.swarnabha.payflow.service.AccountService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService service;

    public record CreateAccountRequest(@NotBlank @Pattern(regexp = "[A-Z]{3}") String currency) {
    }

    public record AccountResponse(Long id, String currency, long balance, String status) {
        static AccountResponse from(Account a) {
            return new AccountResponse(a.getId(), a.getCurrency(), a.getBalance(), a.getStatus());
        }
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse create(@AuthenticationPrincipal Long merchantId,@Valid @RequestBody CreateAccountRequest req) {
        return AccountResponse.from(service.create(merchantId, req.currency()));
    }

    @GetMapping("/{id}")
    public AccountResponse get(@AuthenticationPrincipal Long merchantId, @PathVariable Long id) {
        return AccountResponse.from(service.get(merchantId, id));
    }
}
