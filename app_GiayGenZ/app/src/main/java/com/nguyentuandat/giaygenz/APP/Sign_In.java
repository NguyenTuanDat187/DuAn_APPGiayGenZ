package com.nguyentuandat.giaygenz.APP;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.nguyentuandat.giaygenz.DAO.Account_DAO;
import com.nguyentuandat.giaygenz.R;

public class Sign_In extends AppCompatActivity {

    private EditText edtEmail, edtPassword, edtConfirmPassword;
    private Button btnSignUp;
    private TextView tvLogin;
    private Account_DAO accountDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        // Ánh xạ view
        edtEmail = findViewById(R.id.edtEmail_SignIn);
        edtPassword = findViewById(R.id.edtPassword_SignIn);
        edtConfirmPassword = findViewById(R.id.edtConfirmPassword_SignIn);
        btnSignUp = findViewById(R.id.btnSignUp_SignIn);
        tvLogin = findViewById(R.id.tvLogin_SignIn);

        accountDAO = new Account_DAO(this);

        btnSignUp.setOnClickListener(v -> registerUser());

        tvLogin.setOnClickListener(v -> {
            startActivity(new Intent(Sign_In.this, Log_In.class));
        });
    }

    private void registerUser() {
        String email = edtEmail.getText().toString().trim();
        String password = edtPassword.getText().toString().trim();
        String confirmPassword = edtConfirmPassword.getText().toString().trim();

        if (email.isEmpty()) {
            edtEmail.setError("Vui lòng nhập email");
            edtEmail.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            edtPassword.setError("Vui lòng nhập mật khẩu");
            edtPassword.requestFocus();
            return;
        }

        if (password.length() < 6) {
            edtPassword.setError("Mật khẩu phải từ 6 ký tự");
            edtPassword.requestFocus();
            return;
        }

        if (!password.equals(confirmPassword)) {
            edtConfirmPassword.setError("Mật khẩu xác nhận không khớp");
            edtConfirmPassword.requestFocus();
            return;
        }

        boolean isRegistered = accountDAO.registerAccount(email, password);

        if (isRegistered) {
            Toast.makeText(this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show();

            // Optional: truyền email về màn login
            Intent intent = new Intent(Sign_In.this, Log_In.class);
            intent.putExtra("EMAIL", email);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Email đã tồn tại hoặc có lỗi!", Toast.LENGTH_SHORT).show();
        }
    }
}
