package org.example.model;

import org.example.service.Payment;

public class AstraPay implements Payment {
    String PROVIDER_NAME = "AstraPay";
    @Override
    public void getProviderName() {
        System.out.println(PROVIDER_NAME);
    }

    @Override
    public void pay() {
        System.out.println("Bayar dengan AstraPay");
    }
}
