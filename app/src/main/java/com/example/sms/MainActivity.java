package com.example.sms;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.sms.ui.CourseManagementActivity;
import com.example.sms.ui.EnrollmentManagementActivity;
import com.example.sms.ui.StudentManagementActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnStudents).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, StudentManagementActivity.class));
            }
        });
        findViewById(R.id.btnCourses).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, CourseManagementActivity.class));
            }
        });
        findViewById(R.id.btnEnrollment).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, EnrollmentManagementActivity.class));
            }
        });
    }
}
