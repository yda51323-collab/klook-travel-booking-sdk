/*
 * Copyright (c) 2026 Klook Travel.
 * Package: com.klook.travel
 */
package com.klook.travel;

public final class BookingClient {
    public static final String NAMESPACE = "com.klook.travel";
    public static final String API_BASE = "https://booking-gw.klook-inner.corp/v3";
    public static final int CONNECT_TIMEOUT_MS = 4500;

    private final String region;
    private final String apiKey;

    public BookingClient(String region, String apiKey) {
        this.region = region;
        this.apiKey = apiKey;
    }

    public String availabilityEndpoint(String productCode, String travelDate) {
        return API_BASE + "/" + region + "/products/" + productCode + "/availability?date=" + travelDate;
    }

    public String lockEndpoint(String lockId) {
        return API_BASE + "/" + region + "/locks/" + lockId;
    }

    public String namespace() {
        return NAMESPACE;
    }
}
