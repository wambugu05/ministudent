package com.yourname.ministudentapp;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ViewStudentsActivity extends AppCompatActivity {
    ListView listView;
    DatabaseHelper db;
    ArrayList<String> studentList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_students);

        listView = findViewById(R.id.listView);
        db = new DatabaseHelper(this);
        studentList = new ArrayList<>();

        loadStudents();
    }

    private void loadStudents() {
        Cursor cursor = db.getAllStudents();
        if (cursor.getCount() == 0) {
            studentList.add("No records found");
        } else {
            while (cursor.moveToNext()) {
                studentList.add("Name: " + cursor.getString(1) + "\nEmail: " + cursor.getString(2) + "\nCourse: " + cursor.getString(3));
            }
        }
        ArrayAdapter adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, studentList);
        listView.setAdapter(adapter);
    }
}
