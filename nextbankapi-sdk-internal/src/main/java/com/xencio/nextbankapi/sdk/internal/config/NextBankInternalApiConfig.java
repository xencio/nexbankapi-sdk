package com.xencio.nextbankapi.sdk.internal.config;

import java.time.Duration;

public class NextBankInternalApiConfig {
    private final String baseUrl;
    private final Duration timeout;
    private final String apiKey;
    private final String appId;

    private NextBankInternalApiConfig(Builder builder) {
        this.baseUrl = builder.baseUrl;
        this.timeout = builder.timeout != null ? builder.timeout : Duration.ofSeconds(30);
        this.apiKey = builder.apiKey;
        this.appId = builder.appId;

    }

    public String getBaseUrl() { return baseUrl; }
    public Duration getTimeout() { return timeout; }
    public String getApiKey() { return apiKey; }
    public String getAppId() { return appId; }

    public static class Builder {
        private String baseUrl;
        private Duration timeout;
        private String apiKey;
        private String appId;
        public Builder baseUrl(String baseUrl) { this.baseUrl = baseUrl; return this; }
        public Builder timeout(Duration timeout) { this.timeout = timeout; return this; }
        public Builder apiKey(String apiKey) { this.apiKey = apiKey; return this; }
        public Builder appId(String appId) { this.appId = appId; return this; }
        public NextBankInternalApiConfig build() {
            if (baseUrl == null || baseUrl.isEmpty()) {
                throw new IllegalArgumentException("baseUrl must not be null or empty");
            }
            if (apiKey == null || apiKey.isEmpty()) {
                throw new IllegalArgumentException("apiKey must not be null or empty");
            }
            if (appId == null || appId.isEmpty()) {
                throw new IllegalArgumentException("appId must not be null or empty");
            }
            return new NextBankInternalApiConfig(this);
        }
    }
}