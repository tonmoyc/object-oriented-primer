package com.objectprimer;

public class BitcoinProcessor implements PaymentProcessor {

    private String walletAddress;

    public BitcoinProcessor(String walletAddress) {
        this.walletAddress = walletAddress;
        System.out.println("Bitcoin processor initialized for wallet: " +
                walletAddress.substring(0, 8) + "...");
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing Bitcoin payment of $" + amount);
        System.out.println("Converting USD to BTC...");
        System.out.println("Broadcasting transaction to blockchain...");
        System.out.println("Waiting for confirmations...");
        System.out.println("Bitcoin payment completed!");
    }

    @Override
    public String getPaymentType() {
        return "Bitcoin";
    }

}
