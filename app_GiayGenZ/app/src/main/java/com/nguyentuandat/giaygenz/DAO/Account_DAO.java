package com.nguyentuandat.giaygenz.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.nguyentuandat.giaygenz.DATABASE.DB_HelPer;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Account_DAO {
    private final SQLiteDatabase db;

    public Account_DAO(Context context) {
        DB_HelPer dbHelper = DB_HelPer.getInstance(context);
        db = dbHelper.getWritableDatabase();
    }

    // Kiểm tra email đã tồn tại
    public boolean isEmailExists(String email) {
        Cursor cursor = db.rawQuery("SELECT 1 FROM Account WHERE email = ?", new String[]{email});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // Mã hóa mật khẩu SHA-256
    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashedBytes = digest.digest(password.getBytes());
            StringBuilder hex = new StringBuilder();
            for (byte b : hashedBytes) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            return null;
        }
    }

    // Đăng ký tài khoản
    public boolean registerAccount(String email, String password) {
        // Kiểm tra email đã tồn tại
        if (isEmailExists(email)) {
            Log.d("REGISTER", "Email đã tồn tại");
            return false;
        }

        // Kiểm tra độ dài mật khẩu
        if (password.length() < 6) {
            Log.d("REGISTER", "Mật khẩu quá ngắn");
            return false;
        }

        // Mã hóa mật khẩu
        String hashedPassword = hashPassword(password);
        if (hashedPassword == null) {
            Log.d("REGISTER", "Lỗi mã hóa mật khẩu");
            return false;
        }

        // Tạo dữ liệu mới
        ContentValues values = new ContentValues();
        values.put("email", email);
        values.put("password", hashedPassword); // <-- dòng bạn hỏi nằm ở đây
        values.put("fullname", "");
        values.put("phone", "");
        values.put("address", "");

        // Thêm vào CSDL
        long result = db.insert("Account", null, values);
        Log.d("REGISTER", "Insert result: " + result);
        return result != -1;
    }


    // Đăng nhập
    public boolean checkLogin(String email, String password) {
        String hashedPassword = hashPassword(password);
        if (hashedPassword == null) return false;

        Cursor cursor = db.rawQuery("SELECT 1 FROM Account WHERE email = ? AND password = ?", new String[]{email, hashedPassword});
        boolean isLoggedIn = cursor.getCount() > 0;
        cursor.close();
        return isLoggedIn;
    }

    // ✅ Lấy thông tin người dùng theo email
    public Cursor getUserByEmail(String email) {
        return db.rawQuery("SELECT * FROM Account WHERE email = ?", new String[]{email});
    }

    // ✅ Cập nhật thông tin người dùng
    public boolean updateInfo(String email, String fullname, String phone, String address) {
        ContentValues values = new ContentValues();
        values.put("fullname", fullname);
        values.put("phone", phone);
        values.put("address", address);
        int result = db.update("Account", values, "email = ?", new String[]{email});
        return result > 0;
    }
}
