package com.tourbot.service;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import okhttp3.*;

@Service
public class TouristBotService {

    @Value("${GROQ_API_KEY}")
    private String groqApiKey;

    private static final String GROQ_URL = "https://api.groq.com/openai/v1/chat/completions";
    private final OkHttpClient client = new OkHttpClient();

    public String getTouristInfo(String userPrompt) {
        try {

            JSONObject json = new JSONObject();
            json.put("model", "mixtral-8x7b-32768");
            json.put("temperature", 0.7);

            json.put("messages", new org.json.JSONArray()
                    .put(new JSONObject().put("role", "system").put("content",
                            "Eres un guía turístico experto del mundo entero. Proporciona hoteles, precios estimados, actividades, transporte y tips de viaje."))
                    .put(new JSONObject().put("role", "user").put("content", userPrompt))
            );

            RequestBody body = RequestBody.create(json.toString(), MediaType.parse("application/json"));

            Request request = new Request.Builder()
                    .url(GROQ_URL)
                    .header("Authorization", "Bearer " + groqApiKey)
                    .post(body)
                    .build();

            Response response = client.newCall(request).execute();
            String resString = response.body().string();

            JSONObject parsed = new JSONObject(resString);
            return parsed.getJSONArray("choices").getJSONObject(0)
                    .getJSONObject("message").getString("content");

        } catch (Exception e) {
            e.printStackTrace();
            return "Hubo un error procesando tu solicitud.";
        }
    }
}
