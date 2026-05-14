package com.example.myapplication;

import static com.example.myapplication.R.*;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.example.myapplication.adapters.SecondActivity;

public class MainActivity extends AppCompatActivity {

    TextView editTextMessage;
    TextView editTextMessage2;
    Button btnSend;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextMessage = findViewById(R.id.Message1);
        editTextMessage2 = findViewById(R.id.Message2);
        btnSend = findViewById(R.id.btnSend);

        btnSend.setOnClickListener(v -> {
            String text = editTextMessage.getText().toString();

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("message", text);
            startActivity(intent);
        });
    }
}
