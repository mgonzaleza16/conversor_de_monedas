package com.finance.exchange;

import com.finance.exchange.config.Settings;
import com.finance.exchange.service.ExchangeRateService;
import com.finance.exchange.service.ApiHandler;
import com.finance.exchange.ui.ConsoleUI;

public class Application {
    public static void main(String[] args) {
        // Step 1: Load application settings (API Key, etc.)
        Settings settings = new Settings();

        // Step 2: Prepare the API client with the loaded settings
        ApiHandler apiHandler = new ApiHandler(settings);

        // Step 3: Prepare the exchange service which uses the API client
        ExchangeRateService exchangeService = new ExchangeRateService(apiHandler);

        // Step 4: Prepare the user interface, which uses the exchange service
        ConsoleUI ui = new ConsoleUI(exchangeService);

        // Step 5: Launch the application
        ui.launch();
    }
}