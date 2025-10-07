package com.example.btchuyenactivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileActivity extends AppCompatActivity {

    EditText editTextEmail, editTextPhone, editTextSkype, editTextWeb;
    ImageButton btnSetting;
    TextView tvProfileName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Ánh xạ view
        editTextEmail = findViewById(R.id.editTextemail);
        editTextPhone = findViewById(R.id.editTextphone);
        editTextSkype = findViewById(R.id.editTextskype);
        editTextWeb = findViewById(R.id.editTextweb);
        btnSetting = findViewById(R.id.btnSetting);
        tvProfileName = findViewById(R.id.tvProfileName);

        // Nhận dữ liệu từ LoginActivity
        String username = getIntent().getStringExtra("USERNAME");

        // Hiển thị tên người dùng lên TextView
        if (username != null && !username.isEmpty()) {
            tvProfileName.setText(username);
        }
        // Gán giá trị
        editTextEmail.setText(username + "@gmail.com");
        editTextPhone.setText("0123456789");
        editTextSkype.setText("my.skype.id");
        editTextWeb.setText("www.myfirstwebsite.com");

        // Nút quay lại LoginActivity
        btnSetting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
