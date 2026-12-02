package com.example.studentprofile;



import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {


    EditText name;
    EditText studentId;
    EditText email;
    CheckBox confirm;
    Button save;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_main);


        // Ánh xạ View
        name = findViewById(R.id.edtName);
        studentId = findViewById(R.id.edtStudentId);
        email = findViewById(R.id.edtEmail);
        confirm = findViewById(R.id.cbConfirm);
        save = findViewById(R.id.btnSave);


        // Xử lý nút Lưu
        save.setOnClickListener(v -> {


            String n = name.getText().toString().trim();
            String id = studentId.getText().toString().trim();
            String e = email.getText().toString().trim();


            // Kiểm tra họ tên
            if (n.isEmpty()) {
                name.setError("Nhập họ tên");
                return;
            }


            // Kiểm tra mã sinh viên
            if (id.isEmpty()) {
                studentId.setError("Nhập mã sinh viên");
                return;
            }


            // Kiểm tra email
            if (!Patterns.EMAIL_ADDRESS.matcher(e).matches()) {
                email.setError("Email không hợp lệ");
                return;
            }


            // Kiểm tra CheckBox
            if (!confirm.isChecked()) {
                Toast.makeText(
                        this,
                        "Hãy xác nhận thông tin",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }


            // Thành công
            Toast.makeText(
                    this,
                    "Đã lưu " + n,
                    Toast.LENGTH_LONG
            ).show();
        });
    }
}
