package com.nguyentuandat.giaygenz;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import com.nguyentuandat.giaygenz.APP.Home_App;
import com.nguyentuandat.giaygenz.APP.Sign_In;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(MainActivity.this, Sign_In.class);
                startActivity(intent);
            }
        },1000);
    }
}