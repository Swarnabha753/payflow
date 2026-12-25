package com.swarnabha.payflow.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.swarnabha.payflow.domain.Merchant;
import com.swarnabha.payflow.repository.MerchantRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MerchantService {

    private final MerchantRepository merchants;

    public record Created(Merchant merchant, String rawApiKey) {
    }

    @Transactional
    public Created create(String name, String webhookUrl) {
        String rawKey = ApiKeys.generate("pf_live_");
        Merchant m = new Merchant();
        m.setName(name);
        m.setWebhookUrl(webhookUrl);
        m.setApiKeyHash(ApiKeys.hash(rawKey));
        m.setWebhookSecret(ApiKeys.generate("whsec_"));
        return new Created(merchants.save(m), rawKey);
    }
}
