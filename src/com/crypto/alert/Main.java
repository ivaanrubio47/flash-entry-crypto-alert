package com.crypto.alert;

public class Main {
    public static void main(String[] args) throws Exception {
        BinanceClient binance = new BinanceClient();
        AlertEngine alert = new AlertEngine();
        double lastPrice = binance.getPrice(Config.SYMBOL);

        System.out.println("--- CRYPTO ALERT PRO INICIADO ---");
        System.out.println("Vigilando: " + Config.SYMBOL + " | Precio inicial: " + lastPrice);

        while (true) {
            Thread.sleep(Config.CHECK_INTERVAL_MS);
            double currentPrice = binance.getPrice(Config.SYMBOL);
            double change = ((currentPrice - lastPrice) / lastPrice) * 100;

            if (Math.abs(change) >= Config.ALERT_THRESHOLD) {
                String msg = "⚠️ ALERTA CRIPTO: " + Config.SYMBOL + " ha variado un " + String.format("%.2f", change) + "%! Precio: " + currentPrice;
                alert.sendTelegramMessage(msg);
                System.out.println(msg);
            }
            lastPrice = currentPrice; // Actualizamos para la siguiente vuelta
        }
    }
}