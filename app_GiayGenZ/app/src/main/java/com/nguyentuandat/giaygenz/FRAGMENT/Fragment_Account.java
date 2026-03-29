package com.nguyentuandat.giaygenz.FRAGMENT;

import android.app.AlertDialog;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputEditText;
import com.nguyentuandat.giaygenz.DAO.Account_DAO;
import com.nguyentuandat.giaygenz.R;

public class Fragment_Account extends Fragment {

    private TextView tvFullname, tvEmail, tvPhone, tvAddress;
    private Button btnEdit, btnChangePassword;
    private Account_DAO dao;

    // Giả sử email là khóa để truy vấn người dùng hiện tại
    private String currentUserEmail = "user@gmail.com";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_account, container, false);

        // Ánh xạ view
        tvFullname = view.findViewById(R.id.tvFullname);
        tvEmail = view.findViewById(R.id.tvEmail);
        tvPhone = view.findViewById(R.id.tvPhone);
        tvAddress = view.findViewById(R.id.tvAddress);
        btnEdit = view.findViewById(R.id.btnEdit);
        btnChangePassword = view.findViewById(R.id.btnChangePassword);

        dao = new Account_DAO(getContext());

        // Hiển thị thông tin người dùng
        loadUserInfo();

        // Bắt sự kiện chỉnh sửa
        btnEdit.setOnClickListener(v -> showEditInfoDialog());

        return view;
    }

    private void loadUserInfo() {
        Cursor cursor = dao.getUserByEmail(currentUserEmail);
        if (cursor != null && cursor.moveToFirst()) {
            tvEmail.setText(cursor.getString(cursor.getColumnIndexOrThrow("email")));
            tvFullname.setText(cursor.getString(cursor.getColumnIndexOrThrow("fullname")));
            tvPhone.setText(cursor.getString(cursor.getColumnIndexOrThrow("phone")));
            tvAddress.setText(cursor.getString(cursor.getColumnIndexOrThrow("address")));
        }
    }

    private void showEditInfoDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_edit_account, null);
        builder.setView(dialogView);

        AlertDialog dialog = builder.create();

        TextInputEditText edtFullname = dialogView.findViewById(R.id.edtFullname);
        TextInputEditText edtPhone = dialogView.findViewById(R.id.edtPhone);
        TextInputEditText edtAddress = dialogView.findViewById(R.id.edtAddress);
        Button btnUpdate = dialogView.findViewById(R.id.btnUpdate);
        Button btnCancel = dialogView.findViewById(R.id.btnCancel);

        // Set thông tin hiện tại
        edtFullname.setText(tvFullname.getText().toString());
        edtPhone.setText(tvPhone.getText().toString());
        edtAddress.setText(tvAddress.getText().toString());

        btnUpdate.setOnClickListener(v -> {
            String newFullname = edtFullname.getText().toString().trim();
            String newPhone = edtPhone.getText().toString().trim();
            String newAddress = edtAddress.getText().toString().trim();

            boolean success = dao.updateInfo(currentUserEmail, newFullname, newPhone, newAddress);
            if (success) {
                Toast.makeText(getContext(), "Cập nhật thành công", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
                loadUserInfo(); // Cập nhật lại giao diện
            } else {
                Toast.makeText(getContext(), "Cập nhật thất bại", Toast.LENGTH_SHORT).show();
            }
        });

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }
}
