package com.example.p14morsetrainer;

import androidx.appcompat.app.AppCompatActivity;

import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText etInput;
    Button btnPlay;
    TextView tvResult;

    // Настройки времени (скорость речи)
    final int DOT_DURATION = 200; // Длительность точки (мс)
    final int DASH_DURATION = 600; // Длительность тире (мс) - ровно в 3 раза длиннее

    // Настройки звука
    final int SAMPLE_RATE = 44100; // Частота дискретизации (стандарт)
    final int FREQUENCY = 700;    // Высота звука в Гц (700Гц - классический писк морзе)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etInput = findViewById(R.id.etInput);
        btnPlay = findViewById(R.id.btnPlay);
        tvResult = findViewById(R.id.tvResult);

        btnPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = etInput.getText().toString();
                if (!text.isEmpty()) {
                    startMorseSequence(text);
                }
            }
        });
    }

    private void startMorseSequence(String text) {
        // Запускаем в отдельном потоке
        new Thread(new Runnable() {
            @Override
            public void run() {
                StringBuilder visualBuilder = new StringBuilder();

                for (char c : text.toCharArray()) {
                    String code = MorseDictionary.getCode(c);

                    if (code.equals(" ")) {
                        visualBuilder.append(" / ");
                        updateUI(visualBuilder.toString());
                        sleep(DASH_DURATION); // Пауза между словами
                        continue;
                    }

                    if (!code.isEmpty()) {
                        visualBuilder.append(code).append(" ");
                        updateUI(visualBuilder.toString());

                        // Играем код буквы
                        playCode(code);

                        // Пауза между буквами (длительность тире)
                        sleep(DASH_DURATION);
                    }
                }
            }
        }).start();
    }

    private void playCode(String code) {
        for (char sign : code.toCharArray()) {
            if (sign == '.') {
                playSound(DOT_DURATION); // Короткий гудок
                sleep(DOT_DURATION);     // Пауза после звука (равна точке)
            } else if (sign == '-') {
                playSound(DASH_DURATION); // Длинный непрерывный гудок
                sleep(DOT_DURATION);      // Пауза после звука (равна точке)
            }
        }
    }

    // САМОЕ ВАЖНОЕ: Метод генерации чистого звука (Синусоида)
    private void playSound(int durationMs) {
        // Вычисляем количество сэмплов (точек звука)
        int numSamples = durationMs * SAMPLE_RATE / 1000;
        double[] sample = new double[numSamples];
        byte[] generatedSnd = new byte[2 * numSamples];

        // Генерируем синусоиду (математика звука)
        for (int i = 0; i < numSamples; ++i) {
            sample[i] = Math.sin(2 * Math.PI * i / (SAMPLE_RATE / (double) FREQUENCY));
        }

        // Конвертируем в байты (PCM 16 bit)
        int idx = 0;
        for (final double dVal : sample) {
            // Масштабируем амплитуду (громкость), чтобы не было хрипа (32767 - макс)
            final short val = (short) ((dVal * 32767));
            // 16 bit wav - это 2 байта на сэмпл (Low byte, High byte)
            generatedSnd[idx++] = (byte) (val & 0x00ff);
            generatedSnd[idx++] = (byte) ((val & 0xff00) >>> 8);
        }

        // Создаем аудиотрек и проигрываем
        AudioTrack audioTrack = new AudioTrack(
                AudioManager.STREAM_MUSIC,
                SAMPLE_RATE,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT,
                generatedSnd.length,
                AudioTrack.MODE_STATIC);

        audioTrack.write(generatedSnd, 0, generatedSnd.length);
        audioTrack.play();

        // Ждем, пока проиграет
        sleep(durationMs);

        // Освобождаем память
        audioTrack.release();
    }

    private void sleep(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void updateUI(String text) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                tvResult.setText(text);
            }
        });
    }
}