package com.crypto.alert;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONObject;

public class BinanceClient {
    private final OkHttpClient client = new OkHttpClient();

    public double getPrice(String symbol) throws Exception {
        String url = "https://api.binance.com/api/v3/ticker/price?symbol=" + symbol;
        Request request = new Request.Builder().url(url).build();
        try (Response response = client.newCall(request).execute()) {
            JSONObject json = new JSONObject(response.body().string());
            return json.getDouble("price");
        }
    }
}