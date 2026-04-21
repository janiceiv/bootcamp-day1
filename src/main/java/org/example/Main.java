package org.example;

import org.example.model.AstraPay;
import org.example.model.DokuPay;
import org.example.model.Karyawan;
import org.example.model.Manager;
import org.example.service.Payment;
import org.example.util.CurrencyHelper;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int umur = 17;
        int panjang =18;
        int lebar = 5;
        String nama = "Janice";
        System.out.println("nama saya "+ nama);

        if(panjang > 10){
            System.out.println("panjang bgt");
        }else{
            System.out.println("ok");
        }

        int nilai = 100;

        if(nilai >= 85){
            System.out.println("Grade A");
        } else if (nilai >= 70) {
            System.out.println("Grade B");
        } else{
            System.out.println("Grade D");
        }

        System.out.println("ini FOR");
        for (int i = 1; i <= 10; i++) {
            if(i%2 == 0){
                System.out.println(i);
            }
        }

        System.out.println("ini WHILE");
        int i = 1;
        while (i <=10){
            if(i%2 == 0){
                System.out.println(i);
            }
            i++;
        }

        System.out.println("ini TOTAL");
        int total = 0;
        for (int j = 1; j <= 100 ; j++) {
            total += j;
            if(total >= 4000){
                break;
            }
        }
        System.out.println(total);

        ArrayList<String> alfabet = new ArrayList<String>(List.of("A","B","C"));

        System.out.println(alfabet);

        alfabet.add(1,"D");
        System.out.println(alfabet);

        Collections.sort(alfabet);
        System.out.println(alfabet);

        alfabet.forEach(it->{
            System.out.println(it);
        });

        TreeSet<String> cars = new TreeSet<String>(List.of("Mitsubishi","Audi","Toyota"));
        System.out.println(cars);

        HashSet<String> mobil = new HashSet<String>(List.of("Mitsubishi","Audi","Toyota"));
        System.out.println(mobil);

        HashMap<String, String> score = new HashMap<String, String>();
        score.put("A","100");
        score.put("B","85");
        score.put("C","90");

        for (String a : score.keySet()) {
            System.out.println("key: "+ a + " value: " + score.get(a));
        }

        Karyawan karyawan = new Karyawan("AB234", "Janice", "Ivena",10000000.00);
        System.out.println("Nama: "+karyawan.getNamaDepan() + " gaji "+ CurrencyHelper.formatRupiah(karyawan.getGajiDasar()));

        Karyawan manager = new Manager("ABC123", "Evo", "Widodo", 15000000000.00, 200000.00);
        System.out.println("Nama: "+manager.getNamaDepan() + " gaji "+ CurrencyHelper.formatRupiah(manager.getGajiDasar()));

        Payment astraPay = new AstraPay();
        astraPay.getProviderName();
        astraPay.pay();

        Payment dokuPay = new DokuPay();
        dokuPay.getProviderName();
        dokuPay.pay();
    }
}