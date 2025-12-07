package com.example.p11;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    AnimationDrawable mAnimation;
    ImageView mImageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        mImageView = findViewById(R.id.imageView);

        mImageView.setBackgroundResource(R.drawable.animation);

        // Получаем объект анимации из фона
        mAnimation = (AnimationDrawable) mImageView.getBackground();

        Button mStart = findViewById(R.id.btnStart);
        mStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Запуск анимации
                mAnimation.start();
            }
        });

        Button mStop = findViewById(R.id.btnStop);
        mStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Остановка анимации
                mAnimation.stop();
            }
        });
    }
}