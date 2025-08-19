package com.finance.exchange.ui;

import com.finance.exchange.model.ApiResponse;
import com.finance.exchange.model.CurrencyData;
import com.finance.exchange.service.ExchangeRateService;
import java.util.Scanner;

public class ConsoleUI {
    private final ExchangeRateService exchangeService;
    private final Scanner scanner;

    public ConsoleUI(ExchangeRateService exchangeService) {
        this.exchangeService = exchangeService;
        this.scanner = new Scanner(System.in);
    }

    public void launch() {
        String option;
        System.out.println("--- Welcome to the Currency Exchange CLI ---");
        do {
            displayMainMenu();
            option = scanner.nextLine().trim();
            handleMenuSelection(option);
        } while (!option.equalsIgnoreCase("exit"));
        System.out.println("Thank you for using the service. Goodbye!");
        scanner.close();
    }

    private void displayMainMenu() {
        System.out.println("\n[Main Menu]");
        System.out.println("  'convert' - Perform a new currency conversion");
        System.out.println("  'list'    - Show list of available currencies");
        System.out.println("  'exit'    - Close the application");
        System.out.print("Enter command: ");
    }

    private void handleMenuSelection(String option) {
        switch (option.toLowerCase()) {
            case "convert" -> processConversionRequest();
            case "list" -> displayCurrencyList();
            case "exit" -> {}
            default -> System.out.println("Invalid command. Please try again.");
        }
    }

    private void displayCurrencyList() {
        System.out.println("\n--- Supported Currencies ---");
        System.out.printf("%-10s | %-45s | %-30s%n", "Code", "Country", "Currency Name");
        System.out.println("---------------------------------------------------------------------------------------");
        for (CurrencyData currency : exchangeService.getAvailableCurrencies()) {
            System.out.printf("%-10s | %-45s | %-30s%n", currency.code(), currency.country(), currency.currencyName());
        }
    }

    private void processConversionRequest() {
        System.out.print("Enter source currency code (e.g., USD): ");
        String from = scanner.nextLine().toUpperCase();

        System.out.print("Enter target currency code (e.g., EUR): ");
        String to = scanner.nextLine().toUpperCase();

        System.out.print("Enter amount to convert: ");
        double amount;
        try {
            amount = Double.parseDouble(scanner.nextLine());
            if (amount <= 0) {
                System.out.println("Error: Amount must be a positive number.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid amount. Please enter a number.");
            return;
        }

        ApiResponse result = exchangeService.calculateConversion(from, to, amount);

        if (result != null && result.result().equalsIgnoreCase("success")) {
            System.out.println("\n--- Conversion Result ---");
            System.out.printf("Rate: 1 %s = %.4f %s%n", from, result.conversion_rate(), to);
            System.out.printf("Total: %.2f %s is equal to %.2f %s%n", amount, from, result.conversion_result(), to);
            System.out.println("-------------------------");
        } else {
            System.out.println("\nConversion failed. Please check the currency codes and try again.");
        }
    }
}