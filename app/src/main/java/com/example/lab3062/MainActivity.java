package com.example.lab3062;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Note note1 = new Note();
        Note note2 = new Note();
        User userA = new User();
        User userB = new User();

        note1.title = "LAB3";
        note1.content = "class";
        note1.createdData = "3 July 2026";
        note1.getSummary();

        note2.title = "Share";
        note2.content = "Object";
        note2.createdData = "4 July 2026";
        note2.getSummary();

        userA.name = "A";
        userA.age = 19;
        userA.gender = "male";
        userA.UserLogin = "A.A";
        userA.UserPassword = "A..A";
        userA.login();
        userA.EnterInformation();

        userB.name = "B";
        userB.age = 20;
        userB.gender = "male";
        userB.UserLogin = "B.B";
        userB.UserPassword = "B..B";
        userB.login();
        userB.EnterInformation();
    }
}