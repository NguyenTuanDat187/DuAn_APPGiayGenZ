package com.nguyentuandat.giaygenz.FRAGMENT;

import android.os.Bundle;
import android.os.Handler;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.viewpager.widget.PagerAdapter;
import com.nguyentuandat.giaygenz.ADAPTER.Slide_ADAPTER;
import com.nguyentuandat.giaygenz.R;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class Fragment_Slide extends Fragment {

    private ViewPager viewPager;
    private Slide_ADAPTER slide_adapter;

    private ArrayList<Integer> imageList;
    private int currentPage = 0;
    private Handler handler;
    private Timer timer;
    private ImageButton btnPrevious, btnNext;

    private static final long AUTO_SCROLL_DELAY = 3000; // 3 giây

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_slide, container, false);

        viewPager = view.findViewById(R.id.viewPager);
        btnPrevious = view.findViewById(R.id.btnPrevious);
        btnNext = view.findViewById(R.id.btnNext);

        // Danh sách ảnh
        imageList = new ArrayList<>();
        imageList.add(R.drawable.bn1);
        imageList.add(R.drawable.bn2);
        imageList.add(R.drawable.bn3);
        imageList.add(R.drawable.bn4);
        imageList.add(R.drawable.bn5);

        slide_adapter = new Slide_ADAPTER(getContext(), imageList);
        viewPager.setAdapter(slide_adapter);

        // Auto Slide
        handler = new Handler();
        startAutoSlide();

        // Nút Previous
        btnPrevious.setOnClickListener(v -> {
            if (currentPage > 0) {
                currentPage--;
            } else {
                currentPage = imageList.size() - 1;
            }
            viewPager.setCurrentItem(currentPage, true);
        });

        // Nút Next
        btnNext.setOnClickListener(v -> {
            if (currentPage < imageList.size() - 1) {
                currentPage++;
            } else {
                currentPage = 0;
            }
            viewPager.setCurrentItem(currentPage, true);
        });

        return view;
    }

    private void startAutoSlide() {
        timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                handler.post(() -> {
                    if (currentPage == imageList.size()) {
                        currentPage = 0;
                    }
                    viewPager.setCurrentItem(currentPage++, true);
                });
            }
        }, AUTO_SCROLL_DELAY, AUTO_SCROLL_DELAY);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (timer != null) {
            timer.cancel();
        }
    }
}
