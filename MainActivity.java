package com.example.red_bluelighthead;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;

public class MainActivity extends AppCompatActivity {
    private View redLight, blueLight;
    private Handler handler = new Handler();
    private boolean showRed = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        redLight = findViewById(R.id.redLight);
        blueLight = findViewById(R.id.blueLight);

        startFlashing();
    }

    private void startFlashing() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (showRed) {
                    redLight.setVisibility(View.VISIBLE);
                    blueLight.setVisibility(View.INVISIBLE);
                } else {
                    redLight.setVisibility(View.INVISIBLE);
                    blueLight.setVisibility(View.VISIBLE);
                }
                showRed = !showRed;

                // repeat every 500 milliseconds (0.5 sec)
                handler.postDelayed(this, 500);
            }
        }, 0);
    }
}
