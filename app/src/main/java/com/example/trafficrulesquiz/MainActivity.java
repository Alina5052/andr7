package com.example.trafficrulesquiz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Находим кнопку
        Button btnStart = findViewById(R.id.btn_start);

        // Обработчик нажатия на кнопку
        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Переход на экран с вопросами
                Intent intent = new Intent(MainActivity.this, QuestionActivity.class);
                startActivity(intent);

                // Добавляем анимацию перехода (опционально)
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Можно добавить логику при возвращении на этот экран
    }
}