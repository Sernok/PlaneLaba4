package com.example.samolet;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private ImageView planeImage;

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

        // Инициализация самолета
        planeImage = findViewById(R.id.planeImage);

        // Запуск анимации полета
        startFlyingAnimation();
    }

    private void startFlyingAnimation() {
        // Получаем ширину экрана
        int screenWidth = getResources().getDisplayMetrics().widthPixels;

        // Создаем анимацию движения слева направо
        ObjectAnimator flyAnimator = ObjectAnimator.ofFloat(
                planeImage,
                "translationX",
                -planeImage.getWidth(),
                screenWidth + planeImage.getWidth()
        );

        flyAnimator.setDuration(5000); // 5 секунд на перелет
        flyAnimator.setInterpolator(new LinearInterpolator());
        flyAnimator.setRepeatCount(ValueAnimator.INFINITE); // Бесконечное повторение

        // Добавляем небольшую анимацию покачивания
        ObjectAnimator bobAnimator = ObjectAnimator.ofFloat(
                planeImage,
                "translationY",
                -20f, 0f, -20f
        );
        bobAnimator.setDuration(2000);
        bobAnimator.setRepeatCount(ValueAnimator.INFINITE);

        // Запускаем анимации
        flyAnimator.start();
        bobAnimator.start();
    }
}