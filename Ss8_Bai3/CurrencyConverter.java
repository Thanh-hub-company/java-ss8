package Ss8_Bai3;

import java.text.DecimalFormat;

public class CurrencyConverter {
    private static double rate;

    public static void setRate(double r) {
        if (r <= 0) {
            throw new IllegalArgumentException("Tỉ giá phải lớn hơn 0");
        }
        rate = r;
    }

    public static double getRate() {
        if (rate <= 0) {
            throw new IllegalStateException("Tỉ giá chưa được thiết lập");
        }
        return rate;
    }

    public static double toUSD(int vnd) {
        if (vnd < 0) {
            throw new IllegalArgumentException("Số tiền VND không được âm");
        }
        return vnd / getRate();
    }

    public static String formatUSD(double usd) {
        DecimalFormat df = new DecimalFormat("#,###.00");
        return df.format(usd) + " USD";
    }

    public static void main(String[] args) {
        try {
            CurrencyConverter.setRate(25000);
            int vndAmount = 1_000_000;
            double usdAmount = CurrencyConverter.toUSD(vndAmount);
            System.out.println("Quy đổi: " + CurrencyConverter.formatUSD(usdAmount));
        } catch (Exception e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
    }
}
