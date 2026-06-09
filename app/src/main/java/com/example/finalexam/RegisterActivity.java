package com.example.finalexam;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        String id = getIntent().getStringExtra("id");
        String name = getIntent().getStringExtra("name");
        String pw = getIntent().getStringExtra("pw");
        String gender = getIntent().getStringExtra("gender");

        TextView textviewInfo = findViewById(R.id.text_view_info);
        textviewInfo.setText(
                "아이디 : " + id +
                        "\n이름 :" + name +
                        "\n비밀번호 :" + pw +
                        "\n성별 :" + gender

        );
    }
}