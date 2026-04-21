package org.example.util;

import java.text.NumberFormat;
import java.util.Locale;

public class CurrencyHelper {
    public static String formatRupiah(double nominal){
        Locale localId = new Locale("id", "ID");
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(localId);
        return formatRupiah.format(nominal);
    }
}
