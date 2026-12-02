package class_works;

import java.util.*;

public class Multiple_payment_vendors {

    interface PaymentGateway {
        void processPayment(double amount);
        void refundPayment(double amount);
    }

    class UpiPayment implements PaymentGateway {

        private String pin;

        UpiPayment(String pin) {
            this.pin = pin;
        }

        private boolean validatePin() {
            return pin.matches("\\d{6}");
        }

        @Override
        public void processPayment(double amount) {
            if (validatePin()) {
                System.out.println("UPI payment processed: " + amount);
            } else {
                System.out.println("Invalid UPI PIN");
            }
        }

        @Override
        public void refundPayment(double amount) {
            System.out.println("UPI refund processed: " + amount);
        }
    }

    class CreditCardPayment implements PaymentGateway {

        private String cardNumber;
        private double creditLimit;

        CreditCardPayment(String cardNumber, double creditLimit) {
            this.cardNumber = cardNumber;
            this.creditLimit = creditLimit;
        }

        private boolean validateCard() {
            return cardNumber.matches("\\d{16}");
        }

        @Override
        public void processPayment(double amount) {

            if (!validateCard()) {
                System.out.println("Invalid card number");
                return;
            }

            if (amount > creditLimit) {
                System.out.println("Insufficient credit limit");
                return;
            }

            creditLimit -= amount;

            System.out.println("Credit card payment processed: " + amount);
            System.out.println("Remaining credit limit: " + creditLimit);
        }

        @Override
        public void refundPayment(double amount) {

            creditLimit += amount;

            System.out.println("Credit card refund processed: " + amount);
            System.out.println("Updated credit limit: " + creditLimit);
        }
    }

    // Checkout class
    class Checkout {

        private PaymentGateway gateway;

        Checkout(PaymentGateway gateway) {
            this.gateway = gateway;
        }

        void checkout(double amount) {
            gateway.processPayment(amount);
        }

        void refund(double amount) {
            gateway.refundPayment(amount);
        }
    }

    public static void main(String[] args) {

        Multiple_payment_vendors obj = new Multiple_payment_vendors();

        // UPI
        UpiPayment upi = obj.new UpiPayment("123456");

        Checkout checkout = obj.new Checkout(upi);

        checkout.checkout(500);
        checkout.refund(200);

        System.out.println();

        // Credit Card
        CreditCardPayment card =
                obj.new CreditCardPayment(
                        "1234567890123456",
                        5000
                );

        checkout = obj.new Checkout(card);

        checkout.checkout(1000);
        checkout.refund(300);
    }
}
// isko smjh lena mst oops laga h