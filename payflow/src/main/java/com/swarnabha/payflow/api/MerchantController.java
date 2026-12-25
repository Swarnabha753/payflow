package com.swarnabha.payflow.api;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.swarnabha.payflow.service.MerchantService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/merchants")
@RequiredArgsConstructor
public class MerchantController {

    private final MerchantService service;

    public record CreateMerchantRequest(@NotBlank String name, String webhookUrl) {
    }

    public record MerchantResponse(Long id, String name, String apiKey) {
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MerchantResponse create(@Valid @RequestBody CreateMerchantRequest req) {
        var created = service.create(req.name(), req.webhookUrl());
        return new MerchantResponse(
                created.merchant().getId(),
                created.merchant().getName(),
                created.rawApiKey());
    }
}
