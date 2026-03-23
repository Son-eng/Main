package com.example.bvn;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Khai báo public để QuoteThread có thể truy cập và cập nhật
    public TextView textViewQuote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewQuote = findViewById(R.id.tvQuote);

        // Mỗi lần mở app, gọi API lấy quote ngẫu nhiên trên Thread nền
        // (Không được gọi API trực tiếp ở đây vì sẽ gây NetworkOnMainThreadException)
        ApiThread thread = new ApiThread(this);
        thread.start();
    }
}