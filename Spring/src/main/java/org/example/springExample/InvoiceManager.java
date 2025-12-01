package org.example.springExample;

public class InvoiceManager {
    CalculatorService calculatorService;
    String name;

    public InvoiceManager(CalculatorService calculatorService, String name) {
        System.out.println("Running InvoiceManager constructor");
        this.calculatorService = calculatorService;
        this.name = name;
    }
}
