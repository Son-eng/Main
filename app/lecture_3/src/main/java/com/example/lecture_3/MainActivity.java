package com.example.lecture_3;

import static android.Manifest.permission.READ_MEDIA_IMAGES;

import android.content.ContentResolver;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        AppDatabase db = AppDatabase.getInstance(this);

// Ghi dữ liệu
        db.personDao().insert(new Person("John", 30));
        db.personDao().insert(new Person("Alice", 25));

// Đọc dữ liệu
        List<Person> personList = db.personDao().getAll();
        for (Person p : personList) {
            Log.d("Person", "ID: " + p.id + ", Name: " + p.name + ", Age: " + p.age);
        }




        SharedPreferences sf = getPreferences(MODE_PRIVATE);

        SharedPreferences.Editor editor = sf.edit();
        editor.putString("dulieu", "Gia tri luu tru trong Pref");
        editor.apply();

        String Hello = sf.getString("Hello", "Son");
        Toast.makeText(this, Hello, Toast.LENGTH_LONG).show();


        //        checkAndRequestPermissions();
//
//        if (checkAndRequestPermission()) {
//            readImages();
//        }




        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


    }

//    private void checkAndRequestPermissions() {
//        if (checkSelfPermission(READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
//            requestPermissions(new String[]{READ_MEDIA_IMAGES}, REQUEST_CODE_READ_MEDIA_IMAGES);
//            return false;
//        } else {
//            return true;
//        }
//    }

//    private void readImages() {
//        List<String> images = new ArrayList<>();
//        Uri uri = MediaStore.Images.Media.getContentUri(MediaStore.VOLUME_EXTERNAL);
//        ContentResolver contentResolver = getContentResolver();
//        Cursor cursor = contentResolver.query(uri, null, null, null, null);
//        if (cursor != null) {
//            try {
//                while (cursor.moveToNext()) {
//                    String imagePath = cursor.getString(cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA));
//                    images.add(imagePath);
//                }
//            } catch (Exception e) {
//                e.printStackTrace();
//            } finally {
//                cursor.close();
//            }
//        }
//        Toast.makeText(this, "images: " + images.size(), Toast.LENGTH_LONG).show();
//    }


}