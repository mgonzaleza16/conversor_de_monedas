package com.finance.exchange.model;

public record CurrencyData(
        String code,
        String currencyName,
        String country
) {}