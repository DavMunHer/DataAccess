package org.example.springExample;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        CalculatorService calc1 = (CalculatorService) context.getBean("calculatorService");
        String text = calc1.helloWorld();
        System.out.println(text);
        CalculatorService calc2 = (CalculatorService) context.getBean("calculatorService");
        text = calc2.helloWorld(); // We are still using the same calc instance
        System.out.println(text);


        InvoiceManager gestor = (InvoiceManager) context.getBean("invoiceManager");
        System.out.println(gestor.name);
        System.out.println(gestor.calculatorService.helloWorld());
    }
}
