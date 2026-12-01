package com.example.electricitybillestimator;

import android.widget.EditText;
import java.util.Locale;

public class BillCalculator {

    public static double calcTotal(int units) {
        double total = 0;
        int remaining = units;

        int b1 = Math.min(remaining, 200);  total += b1 * 0.218; remaining -= b1;
        int b2 = Math.min(remaining, 100);  total += b2 * 0.334; remaining -= b2;
        int b3 = Math.min(remaining, 300);  total += b3 * 0.516; remaining -= b3;
        total += remaining * 0.546;
        return total;
    }

    public static double applyRebate(double total, double rebatePercent) {
        return total - (total * rebatePercent / 100.0);
    }

    public static String money(double value) {
        return String.format(Locale.US, "RM %.2f", value);
    }

    public static int readUnits(EditText et) {
        String s = et.getText().toString().trim();
        if (s.isEmpty()) {
            et.setError("Please enter your electricity usage (kWh)");
            et.requestFocus();
            return -1;
        }
        int units;
        try {
            units = Integer.parseInt(s);
        } catch (NumberFormatException e) {
            et.setError("Please enter a whole number");
            et.requestFocus();
            return -1;
        }
        if (units < 1 || units > 1000) {
            et.setError("Usage must be between 1 and 1000 kWh");
            et.requestFocus();
            return -1;
        }
        return units;
    }
}