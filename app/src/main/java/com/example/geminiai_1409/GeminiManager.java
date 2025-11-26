package com.example.geminiai_1409;


import com.google.ai.client.generativeai.GenerativeModel;

public class GeminiManager {
    private static GeminiManager instance;
    private GenerativeModel gemini;


    private GeminiManager() {
        gemini = new GenerativeModel(
                "gemini-2.0-flash",
                BuildConfig.Gemini_API_Key
        );

    }
    public static GeminiManager getInstance () {
        if (instance == null) {
            instance = new GeminiManager();
        }
        return instance;
    }

    public interface GeminiCallback {
        public void onSuccess(String result);

        public void onFailure(Throwable error);
    }

}


