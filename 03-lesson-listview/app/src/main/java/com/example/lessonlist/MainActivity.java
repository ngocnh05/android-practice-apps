package com.example.lessonlist;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ListView lvLessons;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Ánh xạ ListView
        lvLessons = findViewById(R.id.lvLessons);

        // Danh sách bài học
        String[] data = {
                "Môi trường",
                "MVC/MVP/MVVM",
                "Layout",
                "Sự kiện"
        };

        // Tạo Adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                data
        );

        // Gắn Adapter vào ListView
        lvLessons.setAdapter(adapter);

        // Xử lý khi người dùng bấm vào một bài học
        lvLessons.setOnItemClickListener((parent, view, position, id) -> {

            Toast.makeText(
                    MainActivity.this,
                    data[position],
                    Toast.LENGTH_SHORT
            ).show();

        });
    }
}