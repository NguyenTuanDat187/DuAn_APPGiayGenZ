package com.nguyentuandat.giaygenz.ADAPTER;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import com.nguyentuandat.giaygenz.R;
import java.util.List;

public class Slide_ADAPTER extends PagerAdapter {
    private Context context;
    private List<Integer> imageList;
    private LayoutInflater inflater;

    public Slide_ADAPTER(Context context, List<Integer> imageList) {
        this.context = context;
        this.imageList = imageList;
        inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return imageList.size();
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
        return view == object;
    }

    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        View view = inflater.inflate(R.layout.item_slide, container, false);
        ImageView imageView = view.findViewById(R.id.imageSlide);
        imageView.setImageResource(imageList.get(position));

        container.addView(view);
        return view;
    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        container.removeView((View) object);
    }
}
