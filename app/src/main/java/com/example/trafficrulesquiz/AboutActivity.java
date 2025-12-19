package com.example.trafficrulesquiz;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // Находим элементы
        Button btnExit = findViewById(R.id.btn_exit);
        TextView tvDeveloper = findViewById(R.id.tv_developer);
        TextView tvEmail = findViewById(R.id.tv_email);
        TextView tvAddress = findViewById(R.id.tv_address);


         tvDeveloper.setText("Оганисян Алина");
        tvEmail.setText("oganisyan.aalliinnaa@mail.ru");
         tvAddress.setText("Третьяковская ул., 16, Борисоглебск");

        // Обработчик нажатия на кнопку "Выход"
        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showExitConfirmationDialog();
            }
        });
    }

    private void showExitConfirmationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Выход");
        builder.setMessage("Вы уверены, что хотите выйти из приложения?");

        builder.setPositiveButton("Да", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                exitApplication();
            }
        });

        builder.setNegativeButton("Нет", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });

        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void exitApplication() {
        // Закрываем все активности и выходим из приложения
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        intent.putExtra("EXIT", true);
        startActivity(intent);

        // Альтернативный способ - закрыть приложение
        finishAffinity();
        System.exit(0);
    }

    @Override
    public void onBackPressed() {
        // При нажатии кнопки "Назад" возвращаемся на предыдущий экран
        super.onBackPressed();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}