package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);


        EditText inputUser = findViewById(R.id.username_input);
        EditText inputPass = findViewById(R.id.password_input);
        Button btnSignIn = findViewById(R.id.login_button);

        btnSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = inputUser.getText().toString().trim();
                String password = inputPass.getText().toString().trim();

                // Validation:Username (6+) and Password (8+)
                if (username.length() >= 6 && password.length() >= 8) {
                    Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                    startActivity(intent);
                } else {
                    if (username.length() < 6) {
                        inputUser.setError("Min 6 characters");
                    }
                    if (password.length() < 8) {
                        inputPass.setError("Min 8 characters");
                    }
                }
            }
        });
    }
}