package com.nguyentuandat.giaygenz.APP;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.nguyentuandat.giaygenz.DAO.Account_DAO;
import com.nguyentuandat.giaygenz.R;

public class Log_In extends AppCompatActivity {
    private EditText edtEmail_LogIn, edtPassword_LogIn;
    private TextView tvSignUp_LogIn;
    private Button btnLogin_LogIn;
    private CheckBox cbRememberMe_LogIn;
    private Account_DAO accountDAO;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_in);

        edtEmail_LogIn = findViewById(R.id.edtEmail_LogIn);
        edtPassword_LogIn = findViewById(R.id.edtPassword_LogIn);
        btnLogin_LogIn = findViewById(R.id.btnLogin_LogIn);
        tvSignUp_LogIn = findViewById(R.id.tvSignUp_LogIn);
        cbRememberMe_LogIn = findViewById(R.id.cbRememberMe_LogIn);

        accountDAO = new Account_DAO(this);
        sharedPreferences = getSharedPreferences("LoginPrefs", MODE_PRIVATE);

        // Nhận email từ Sign_In.java nếu có
        String receivedEmail = getIntent().getStringExtra("EMAIL");
        if (receivedEmail != null) {
            edtEmail_LogIn.setText(receivedEmail);
        }

        checkRememberedAccount();

        btnLogin_LogIn.setOnClickListener(v -> loginUser());

        tvSignUp_LogIn.setOnClickListener(v -> {
            startActivity(new Intent(Log_In.this, Sign_In.class));
        });
    }

    private void loginUser() {
        String email = edtEmail_LogIn.getText().toString().trim();
        String password = edtPassword_LogIn.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (accountDAO.checkLogin(email, password)) {
            Toast.makeText(this, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show();

            SharedPreferences.Editor editor = sharedPreferences.edit();
            if (cbRememberMe_LogIn.isChecked()) {
                // Lưu cả email và mật khẩu nếu chọn "Nhớ tài khoản"
                editor.putString("EMAIL", email);
                editor.putString("PASSWORD", password);
                editor.putBoolean("REMEMBER", true);
            } else {
                // Xóa thông tin nếu bỏ chọn
                editor.clear();
            }
            editor.apply();

            startActivity(new Intent(Log_In.this, Home_App.class));
            finish();
        } else {
            Toast.makeText(this, "Sai email hoặc mật khẩu!", Toast.LENGTH_SHORT).show();
        }
    }

    private void checkRememberedAccount() {
        boolean isRemembered = sharedPreferences.getBoolean("REMEMBER", false);
        if (isRemembered) {
            String savedEmail = sharedPreferences.getString("EMAIL", "");
            String savedPassword = sharedPreferences.getString("PASSWORD", "");
            edtEmail_LogIn.setText(savedEmail);
            edtPassword_LogIn.setText(savedPassword);
            cbRememberMe_LogIn.setChecked(true);
        }
    }
}
