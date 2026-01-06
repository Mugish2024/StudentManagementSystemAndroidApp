package com.example.sms.dao;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "sms.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE faculties (" +
                "facultyId INTEGER PRIMARY KEY AUTOINCREMENT," +
                "facultyName TEXT NOT NULL," +
                "deanName TEXT" +
                ");");

        db.execSQL("CREATE TABLE courses (" +
                "courseId INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title TEXT NOT NULL," +
                "code TEXT UNIQUE," +
                "credits INTEGER" +
                ");");
        db.execSQL("CREATE INDEX idx_courses_code ON courses(code);");

        db.execSQL("CREATE TABLE students (" +
                "studentId INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "gender TEXT," +
                "email TEXT UNIQUE," +
                "phone TEXT" +
                ");");
        db.execSQL("CREATE INDEX idx_students_email ON students(email);");

        db.execSQL("CREATE TABLE student_faculty (" +
                "studentId INTEGER NOT NULL," +
                "facultyId INTEGER NOT NULL," +
                "PRIMARY KEY (studentId, facultyId)," +
                "FOREIGN KEY (studentId) REFERENCES students(studentId) ON DELETE CASCADE," +
                "FOREIGN KEY (facultyId) REFERENCES faculties(facultyId) ON DELETE CASCADE" +
                ");");
        db.execSQL("CREATE INDEX idx_student_faculty_student ON student_faculty(studentId);");
        db.execSQL("CREATE INDEX idx_student_faculty_faculty ON student_faculty(facultyId);");

        db.execSQL("CREATE TABLE course_faculty (" +
                "courseId INTEGER NOT NULL," +
                "facultyId INTEGER NOT NULL," +
                "PRIMARY KEY (courseId, facultyId)," +
                "FOREIGN KEY (courseId) REFERENCES courses(courseId) ON DELETE CASCADE," +
                "FOREIGN KEY (facultyId) REFERENCES faculties(facultyId) ON DELETE CASCADE" +
                ");");
        db.execSQL("CREATE INDEX idx_course_faculty_course ON course_faculty(courseId);");
        db.execSQL("CREATE INDEX idx_course_faculty_faculty ON course_faculty(facultyId);");

        db.execSQL("CREATE TABLE course_student (" +
                "courseId INTEGER NOT NULL," +
                "studentId INTEGER NOT NULL," +
                "PRIMARY KEY (courseId, studentId)," +
                "FOREIGN KEY (courseId) REFERENCES courses(courseId) ON DELETE CASCADE," +
                "FOREIGN KEY (studentId) REFERENCES students(studentId) ON DELETE CASCADE" +
                ");");
        db.execSQL("CREATE INDEX idx_course_student_course ON course_student(courseId);");
        db.execSQL("CREATE INDEX idx_course_student_student ON course_student(studentId);");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS course_student");
        db.execSQL("DROP TABLE IF EXISTS course_faculty");
        db.execSQL("DROP TABLE IF EXISTS student_faculty");
        db.execSQL("DROP TABLE IF EXISTS students");
        db.execSQL("DROP TABLE IF EXISTS courses");
        db.execSQL("DROP TABLE IF EXISTS faculties");
        onCreate(db);
    }
}
