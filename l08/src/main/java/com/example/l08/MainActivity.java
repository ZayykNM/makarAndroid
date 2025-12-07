package com.example.l08;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import java.io.IOException;

public class MainActivity extends AppCompatActivity {
    static final int GALLERY_REQUEST = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button button = findViewById(R.id.button);

        // Обработчик нажатия на кнопку
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Создаем интент для выбора данных
                Intent photoPickerIntent = new Intent(Intent.ACTION_PICK);
                // Указываем тип данных - изображения
                photoPickerIntent.setType("image/*");
                // Запускаем активность и ждем результат (deprecated, но по заданию нужно так)
                startActivityForResult(photoPickerIntent, GALLERY_REQUEST);
            }
        });
    }

    // Метод, который срабатывает, когда мы возвращаемся из Галереи
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent imageReturnedIntent) {
        super.onActivityResult(requestCode, resultCode, imageReturnedIntent);

        ImageView imageView = findViewById(R.id.imageView);
        Bitmap bitmap = null;

        switch (requestCode) {
            case GALLERY_REQUEST:
                if (resultCode == RESULT_OK) {
                    // Получаем URI выбранной картинки
                    Uri selectedImage = imageReturnedIntent.getData();
                    try {
                        // Превращаем URI в Bitmap (изображение)
                        bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), selectedImage);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    // Устанавливаем картинку в ImageView
                    imageView.setImageBitmap(bitmap);
                }
        }
    }
}