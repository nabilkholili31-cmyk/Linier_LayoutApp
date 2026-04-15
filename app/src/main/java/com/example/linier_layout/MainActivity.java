package com.example.linier_layout;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // pastikan nama XML sama

        // Inisialisasi komponen
        etEmail = findViewById(R.id.et_email);
        etPassword = findViewById(R.id.et_password);
        btnLogin = findViewById(R.id.btn_login);

        // Event tombol login
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = etEmail.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                // Validasi input
                if (TextUtils.isEmpty(email)) {
                    etEmail.setError("Email belum diisi");
                    return;
                }

                if (TextUtils.isEmpty(password)) {
                    etPassword.setError("Password belum diisi");
                    return;
                }

                // Dummy login (contoh)
                if (email.equals("admin@gmail.com") && password.equals("123456")) {
                    Toast.makeText(MainActivity.this, "Login Berhasil 😎", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Email atau Password salah!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}