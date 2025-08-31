package com.ankit.stopwatchapp;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvTimer, tvRecord1, tvRecord2, tvRecord3, tvRecord4, tvRecord5;
    private Button btnStart, btnHold, btnReset, btnStop, btnRecord;

    private Handler handler = new Handler();
    private long startTime = 0L;
    private long timeInMillis = 0L;
    private long timeSwapBuff = 0L;
    private long updateTime = 0L;

    private int recordCount = 0;

    private Runnable updateTimer = new Runnable() {
        @Override
        public void run() {
            timeInMillis = System.currentTimeMillis() - startTime;
            updateTime = timeSwapBuff + timeInMillis;

            int secs = (int) (updateTime / 1000);
            int mins = secs / 60;
            secs = secs % 60;
            int milliseconds = (int) (updateTime % 1000);

            tvTimer.setText("" + mins + ":"
                    + String.format("%02d", secs) + ":"
                    + String.format("%03d", milliseconds));

            handler.postDelayed(this, 0);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTimer = findViewById(R.id.tvTimer);
        tvRecord1 = findViewById(R.id.tvRecord1);
        tvRecord2 = findViewById(R.id.tvRecord2);
        tvRecord3 = findViewById(R.id.tvRecord3);
        tvRecord4 = findViewById(R.id.tvRecord4);
        tvRecord5 = findViewById(R.id.tvRecord5);

        btnStart = findViewById(R.id.btnStart);
        btnHold = findViewById(R.id.btnHold);
        btnReset = findViewById(R.id.btnReset);
        btnStop = findViewById(R.id.btnStop);
        btnRecord = findViewById(R.id.btnRecord);

        btnStart.setOnClickListener(v -> {
            startTime = System.currentTimeMillis();
            handler.postDelayed(updateTimer, 0);
        });

        btnHold.setOnClickListener(v -> {
            timeSwapBuff += timeInMillis;
            handler.removeCallbacks(updateTimer);
        });

        btnReset.setOnClickListener(v -> {
            startTime = 0L;
            timeInMillis = 0L;
            timeSwapBuff = 0L;
            updateTime = 0L;
            tvTimer.setText("0:00:000");
            handler.removeCallbacks(updateTimer);
        });

        btnStop.setOnClickListener(v -> {
            handler.removeCallbacks(updateTimer);
            clearRecords();
        });

        btnRecord.setOnClickListener(v -> {
            recordCount++;
            String recordTime = tvTimer.getText().toString();
            switch (recordCount) {
                case 1: tvRecord1.setText("Record 1: " + recordTime); break;
                case 2: tvRecord2.setText("Record 2: " + recordTime); break;
                case 3: tvRecord3.setText("Record 3: " + recordTime); break;
                case 4: tvRecord4.setText("Record 4: " + recordTime); break;
                case 5: tvRecord5.setText("Record 5: " + recordTime); break;
            }
            if (recordCount >= 5) {
                recordCount = 0;
            }
        });
    }

    
    private void clearRecords() {
        tvRecord1.setText("Record 1: ");
        tvRecord2.setText("Record 2: ");
        tvRecord3.setText("Record 3: ");
        tvRecord4.setText("Record 4: ");
        tvRecord5.setText("Record 5: ");
        recordCount = 0;
    }
}
