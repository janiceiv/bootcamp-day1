package org.example.model;

import org.example.service.Payment;

public class DokuPay implements Payment {
    public static final String PROVIDER_NAME = "DokuPay";
    @Override
    public void getProviderName() {
        System.out.println(PROVIDER_NAME);
    }

    @Override
    public void pay() {
        System.out.println("Bayar dengan DokuPay");
    }
}
