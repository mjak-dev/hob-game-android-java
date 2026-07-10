package com.excersice.hobgame;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ClipDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private ProgressBar progressBar;
    private TextView tvTime;
    private Button btnStart;
    private ImageView iv_clip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        progressBar = findViewById(R.id.activityMain_progressBar);
        tvTime      = findViewById(R.id.activityMain_tvTime);
        btnStart    = findViewById(R.id.activityMain_btnStartTimer);
        iv_clip     = findViewById(R.id.activityMain_imageView_clip);

        btnStart.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        ((ClipDrawable) iv_clip.getDrawable()).setLevel(20);


        long totalTimerLength = 10000;
        new CountDownTimer(totalTimerLength, 100) {

            @Override
            public void onTick(long millisUntilFinished) {
                int progressTime = (int) (millisUntilFinished / 100);
                progressBar.setProgress(progressTime);

                int second = (int) millisUntilFinished / 1000;
                int minutes = 0;

                while (second >= 60) {
                    second /= 60;
                    minutes++;
                }

                tvTime.setText(minutes + ":" + second);


                if (progressBar.getProgress() <= 15) {
                    progressBar.setBackgroundColor(Color.RED);
                }

            }

            @Override
            public void onFinish() {
                Toast.makeText(MainActivity.this, "progress End", Toast.LENGTH_SHORT).show();
            }

        }.start();

    }
}