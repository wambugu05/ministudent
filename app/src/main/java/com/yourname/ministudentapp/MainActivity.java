package com.yourname.ministudentapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText etName, etEmail, etCourse;
    Button btnAdd, btnView, btnLogout;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etCourse = findViewById(R.id.etCourse);
        btnAdd = findViewById(R.id.btnAdd);
        btnView = findViewById(R.id.btnView);
        btnLogout = findViewById(R.id.btnLogout);

        btnAdd.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String email = etEmail.getText().toString();
            String course = etCourse.getText().toString();

            if (name.isEmpty() || email.isEmpty() || course.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                if (db.addStudent(name, email, course)) {
                    Toast.makeText(this, "Student Registered", Toast.LENGTH_SHORT).show();
                    etName.setText("");
                    etEmail.setText("");
                    etCourse.setText("");
                } else {
                    Toast.makeText(this, "Error in Registration", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnView.setOnClickListener(v -> {
            startActivity(new Intent(this, ViewStudentsActivity.class));
        });

        btnLogout.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}
