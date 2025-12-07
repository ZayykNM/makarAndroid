package com.example.p10;

import androidx.appcompat.app.AppCompatActivity;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.VideoView;

public class MainActivity extends AppCompatActivity {

    VideoView videoPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        videoPlayer = findViewById(R.id.videoPlayer);

        Uri myVideoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.video);

        videoPlayer.setVideoURI(myVideoUri);
    }

    // Метод для кнопки Play
    public void play(View view) {
        videoPlayer.start();
    }

    // Метод для кнопки Pause
    public void pause(View view) {
        videoPlayer.pause();
    }

    // Метод для кнопки Stop
    public void stop(View view) {
        videoPlayer.stopPlayback();
        videoPlayer.resume();
    }
}