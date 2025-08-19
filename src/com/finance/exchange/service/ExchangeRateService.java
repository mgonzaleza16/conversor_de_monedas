package com.finance.exchange.service;

import com.finance.exchange.model.ApiResponse;
import com.finance.exchange.model.CurrencyData;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

public class ExchangeRateService {
    private final ApiHandler apiHandler;
    private List<CurrencyData> currencyDataList;

    public ExchangeRateService(ApiHandler apiHandler) {
        this.apiHandler = apiHandler;
        loadCurrencyData();
    }

    private void loadCurrencyData() {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("currency_data.json")) {
            if (is == null) {
                System.err.println("Error: Could not find currency_data.json");
                currencyDataList = Collections.emptyList();
                return;
            }
            InputStreamReader reader = new InputStreamReader(is);
            Type listType = new TypeToken<List<CurrencyData>>() {}.getType();
            currencyDataList = new Gson().fromJson(reader, listType);
        } catch (Exception e) {
            System.err.println("Error reading currency data: " + e.getMessage());
            currencyDataList = Collections.emptyList();
        }
    }

    public List<CurrencyData> getAvailableCurrencies() {
        return currencyDataList;
    }

    public ApiResponse calculateConversion(String from, String to, double amount) {
        ApiResponse response = apiHandler.fetchExchangeRate(from, to);

        if (response != null && response.result().equalsIgnoreCase("success")) {
            double conversionResult = amount * response.conversion_rate();
            // Create a new response object with the calculated total amount
            return new ApiResponse(
                    response.result(),
                    response.base_code(),
                    response.target_code(),
                    response.conversion_rate(),
                    conversionResult
            );
        }
        return response;
    }
}