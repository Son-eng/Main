package com.example.bvn;

import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiThread extends Thread {

    private final MainActivity activity;

    public ApiThread(MainActivity activity) {
        this.activity = activity;
    }

    @Override
    public void run() {
        try {
            // 1. Mở kết nối đến API
            URL url = new URL("https://dummyjson.com/quotes/random");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();

            // 2. Đọc dữ liệu phản hồi
            InputStream inputStream = connection.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // 3. Phân tích JSON
            // Ví dụ response: {"id":7,"quote":"Life is what happens...","author":"John Lennon"}
            JSONObject jsonObject = new JSONObject(response.toString());
            String quote  = jsonObject.getString("quote");
            String author = jsonObject.getString("author");

            // 4. Ghép nội dung hiển thị
            String display = "\"" + quote + "\"\n\n— " + author;

            // 5. Cập nhật UI trên Main Thread (tránh lỗi CalledFromWrongThreadException)
            activity.runOnUiThread(() -> {
                activity.textViewQuote.setText(display);
            });

        } catch (Exception e) {
            // Hiển thị thông báo lỗi nếu không tải được
            activity.runOnUiThread(() -> {
                activity.textViewQuote.setText("Không thể tải quote. Vui lòng kiểm tra kết nối mạng.");
            });
            e.printStackTrace();
        }
    }
}
