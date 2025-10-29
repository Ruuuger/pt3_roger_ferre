package com.example.pt3_roger_ferre;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    int cCreate = 0, cStart = 0, cRestart = 0, cResume = 0, cPause = 0, cStop = 0, cDestroy = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tv = findViewById(R.id.tvCreate);
        cCreate++;
        tv.setText("onCreate() → ejecutado " + cCreate + " veces");
    }

    @Override
    protected void onStart() {
        super.onStart();
        TextView tv = findViewById(R.id.tvStart);
        cStart++;
        tv.setText("onStart() → ejecutado " + cStart + " veces");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        TextView tv = findViewById(R.id.tvRestart);
        cRestart++;
        tv.setText("onRestart() → ejecutado " + cRestart + " veces");
    }

    @Override
    protected void onResume() {
        super.onResume();
        TextView tv = findViewById(R.id.tvResume);
        cResume++;
        tv.setText("onResume() → ejecutado " + cResume + " veces");
    }

    @Override
    protected void onPause() {
        super.onPause();
        TextView tv = findViewById(R.id.tvPause);
        cPause++;
        tv.setText("onPause() → ejecutado " + cPause + " veces");
    }

    @Override
    protected void onStop() {
        super.onStop();
        TextView tv = findViewById(R.id.tvStop);
        cStop++;
        tv.setText("onStop() → ejecutado " + cStop + " veces");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        TextView tv = findViewById(R.id.tvDestroy);
        cDestroy++;
        tv.setText("onDestroy() → ejecutado " + cDestroy + " veces");
    }
}
