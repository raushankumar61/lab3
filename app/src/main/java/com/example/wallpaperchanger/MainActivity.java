package com.example.wallpaperchanger;

import android.annotation.SuppressLint;
import android.app.WallpaperManager;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

public class MainActivity extends AppCompatActivity {
    Button changewallpaper;
    Timer mytimer;
    Drawable drawable;
    WallpaperManager wpm;
    int id = 1;
    boolean isRunning = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        mytimer = new Timer();
        wpm = WallpaperManager.getInstance(this);
        changewallpaper = findViewById(R.id.btn_click);
        changewallpaper.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!isRunning) {
                    setWallpaper();
                    isRunning = true;
                }
            }
        });
    }

    private void setWallpaper() {
        mytimer.schedule(new TimerTask() {
            @SuppressLint("UseCompatLoadingForDrawables")
            @Override
            public void run() {
                if (id == 1) {
                    drawable = getDrawable(R.drawable.one);
                    id++;
                } else if (id == 2) {
                    drawable = getDrawable(R.drawable.two);
                    id++;
                } else if (id == 3) {
                    drawable = getDrawable(R.drawable.three);
                    id++;
                } else if (id == 4) {
                    drawable = getDrawable(R.drawable.four);
                    id++;
                } else if (id == 5) {
                    drawable = getDrawable(R.drawable.five);
                    id = 1;
                }
                Bitmap wallpaper = ((BitmapDrawable) drawable).getBitmap();
                try {
                    wpm.setBitmap(wallpaper);
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(MainActivity.this, "Wallpaper changed", Toast.LENGTH_SHORT).show();
                        }
                    });
                } catch (IOException e) {
                    e.printStackTrace();
                }

            }
        }, 0, 3000);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mytimer != null) {
            mytimer.cancel();
        }
    }
}