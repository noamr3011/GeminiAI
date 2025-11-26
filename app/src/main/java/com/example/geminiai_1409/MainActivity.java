package com.example.geminiai_1409;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button ask;
    EditText quest;
    TextView result;
    String question;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ask = findViewById(R.id.btAsk);
        result = findViewById(R.id.tvResult);
        quest = findViewById(R.id.edQuest);
        GeminiChatManager chatManager = GeminiChatManager.getInstance("You are a helpful assistant");

        ask.setOnClickListener(view -> {
            question = quest.getText().toString();
            chatManager.sendChatMessage(question, new GeminiManager.GeminiCallback() {
                @Override
                public void onSuccess(String answer) {
                    result.setText(answer);
                }

                @Override
                public void onFailure(Throwable error) {
                    result.setText(error.getMessage());
                }
            });
        });

    }
}