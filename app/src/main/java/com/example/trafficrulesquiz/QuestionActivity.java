package com.example.trafficrulesquiz;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class QuestionActivity extends AppCompatActivity {

    private RadioGroup radioGroup;
    private TextView tvWrongAnswer;
    private RadioButton rbAnswer1, rbAnswer2, rbAnswer3, rbAnswer4;

    // Правильный ответ - 3 (Велосипедисту и пешеходам)
    private final int CORRECT_ANSWER = 3;
    private Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question);

        // Инициализация элементов
        initViews();

        // Настройка слушателя для RadioGroup
        setupRadioGroupListener();
    }

    private void initViews() {
        radioGroup = findViewById(R.id.rg_answers);
        tvWrongAnswer = findViewById(R.id.tv_wrong_answer);
        rbAnswer1 = findViewById(R.id.rb_answer1);
        rbAnswer2 = findViewById(R.id.rb_answer2);
        rbAnswer3 = findViewById(R.id.rb_answer3);
        rbAnswer4 = findViewById(R.id.rb_answer4);
    }

    private void setupRadioGroupListener() {
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                // Определяем выбранный ответ
                int selectedAnswer = getSelectedAnswer(checkedId);

                if (selectedAnswer == CORRECT_ANSWER) {
                    // Правильный ответ - переход на CongratsActivity
                    Intent intent = new Intent(QuestionActivity.this, CongratsActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    // Неправильный ответ
                    showWrongAnswer(checkedId);
                }
            }
        });
    }

    private int getSelectedAnswer(int checkedId) {
        if (checkedId == R.id.rb_answer1) return 1;
        if (checkedId == R.id.rb_answer2) return 2;
        if (checkedId == R.id.rb_answer3) return 3;
        if (checkedId == R.id.rb_answer4) return 4;
        return 0;
    }

    private void showWrongAnswer(int checkedId) {
        // Находим выбранный RadioButton
        RadioButton selectedRadioButton = findViewById(checkedId);

        if (selectedRadioButton != null) {
            // Меняем цвет текста на красный
            selectedRadioButton.setTextColor(Color.RED);

            // Показываем сообщение "Неправильно!"
            tvWrongAnswer.setVisibility(View.VISIBLE);

            // Блокируем RadioGroup
            radioGroup.setEnabled(false);

            // Через 5 секунд перезапускаем
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    resetQuestion();
                }
            }, 5000);
        }
    }

    private void resetQuestion() {
        // Сбрасываем выбор
        radioGroup.clearCheck();

        // Восстанавливаем цвет текста у всех RadioButton
        resetRadioButtonColors();

        // Скрываем сообщение об ошибке
        tvWrongAnswer.setVisibility(View.GONE);

        // Разблокируем RadioGroup
        radioGroup.setEnabled(true);
    }

    private void resetRadioButtonColors() {
        rbAnswer1.setTextColor(Color.BLACK);
        rbAnswer2.setTextColor(Color.BLACK);
        rbAnswer3.setTextColor(Color.BLACK);
        rbAnswer4.setTextColor(Color.BLACK);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Убираем все отложенные задачи при уничтожении активности
        handler.removeCallbacksAndMessages(null);
    }
}