package org.example.Clases;

public class PaymentService {

    private Logger logger = Logger.getInstance();

    public void processPayment(double amount) {
        logger.log("PaymentService: Procesando pago de " + amount + "€");
    }
}
