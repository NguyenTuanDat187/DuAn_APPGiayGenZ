package com.nguyentuandat.giaygenz.APP;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import com.nguyentuandat.giaygenz.FRAGMENT.Fragment_Account;
import com.nguyentuandat.giaygenz.FRAGMENT.Fragment_Slide;
import com.nguyentuandat.giaygenz.R;

public class Home_App extends AppCompatActivity {

    private Toolbar toolbar_top;
    private LinearLayout linear_timkiem, linear_giohang, linear_home, linear_thongbao, linear_donhang, linear_canhan;
    private FrameLayout frame_layoutTong;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_app);

        // Ánh xạ Toolbar và các view
        toolbar_top = findViewById(R.id.toolbar_top);
        linear_timkiem = findViewById(R.id.linear_timkiem);
        linear_giohang = findViewById(R.id.linear_giohang);
        linear_home = findViewById(R.id.linear_home);
        linear_thongbao = findViewById(R.id.linear_thongbao);
        linear_donhang = findViewById(R.id.linear_donhang);
        linear_canhan = findViewById(R.id.linear_canhan);
        frame_layoutTong = findViewById(R.id.frame_layoutTong);
        setSupportActionBar(toolbar_top);  // Đặt toolbar làm action bar

        // Đặt tiêu đề "Home" và kích hoạt nút quay lại
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);  // Hiển thị nút quay lại
            getSupportActionBar().setTitle("Home");  // Đặt tiêu đề cho activity
        }

        // Load Fragment Slide mặc định vào container giữa 2 Toolbar
        loadFragment(new Fragment_Slide(), R.id.fragment_slide);

        // Sự kiện nhấn vào "Cá nhân": chuyển sang Fragment_Account trong toàn bộ vùng giữa hai Toolbar
        linear_canhan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Hiển thị Fragment_Account trong toàn bộ vùng giữa hai Toolbar
                loadFragment(new Fragment_Account(), R.id.frame_layoutTong);
            }
        });

        // Sự kiện nhấn vào "Trang chủ": tạo một Intent mới và chuyển đến trang chủ
        linear_home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Home_App.this, Home_App.class);
                startActivity(intent);
            }
        });
    }

    // Hàm load Fragment vào Layout dựa trên container id truyền vào
    private void loadFragment(Fragment fragment, int containerId) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(containerId, fragment);
        // Thêm vào BackStack nếu muốn có khả năng quay lại Fragment trước đó
        fragmentTransaction.addToBackStack(null);
        fragmentTransaction.commit();
    }

    // Xử lý sự kiện nhấn nút quay lại trên Toolbar
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                // Xử lý hành động quay lại (hoặc kết thúc activity)
                onBackPressed();  // Gọi onBackPressed để quay lại màn hình trước đó
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }
}
