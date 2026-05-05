package com.crypto.alert;
import okhttp3.*;

public class AlertEngine {
    public void sendTelegramMessage(String message) {
        OkHttpClient client = new OkHttpClient();
        String url = "https://api.telegram.org/bot" + Config.TELEGRAM_TOKEN +
                "/sendMessage?chat_id=" + Config.CHAT_ID + "&text=" + message;

        Request request = new Request.Builder().url(url).build();

        // El try-with-resources (el paréntesis después del try) cierra la respuesta automáticamente
        try (Response response = client.newCall(request).execute()) {
            // No hace falta hacer nada aquí, al salir del try se cierra la conexión sola
            if (!response.isSuccessful()) {
                System.err.println("Error en Telegram: " + response.code());
            }
        } catch (Exception e) {
            System.err.println("Error de red: " + e.getMessage());
        }
    }
}