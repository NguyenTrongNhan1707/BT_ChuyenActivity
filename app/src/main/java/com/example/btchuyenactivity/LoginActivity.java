package com.example.btchuyenactivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast; // Import Toast để hiển thị thông báo

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    EditText edtUsername, edtPassword;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Ánh xạ
        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);

        // Khi bấm LOGIN ME
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Lấy dữ liệu và loại bỏ khoảng trắng thừa
                String username = edtUsername.getText().toString().trim();
                String password = edtPassword.getText().toString().trim(); // Lấy cả password

                // KIỂM TRA ĐIỀU KIỆN
                if (username.isEmpty() || password.isEmpty()) {
                    // Nếu một trong hai trường (hoặc cả hai) trống
                    Toast.makeText(LoginActivity.this, "Vui lòng nhập đầy đủ Tên đăng nhập và Mật khẩu!", Toast.LENGTH_SHORT).show();

                    // thêm focus vào trường còn trống
                    if (username.isEmpty()) {
                        edtUsername.requestFocus();
                    } else {
                        edtPassword.requestFocus();
                    }
                } else {
                    // Nếu cả hai trường đều đã được nhập (logic login thành công)
                    // Gửi username sang ProfileActivity
                    Intent intent = new Intent(LoginActivity.this, ProfileActivity.class);
                    // Truyền tên đăng nhập
                    intent.putExtra("USERNAME", username);
                    startActivity(intent);
                }
            }
        });
    }
}