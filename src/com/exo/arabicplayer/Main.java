package com.exo.arabicplayer;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.Gravity;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;

import java.io.IOException;

public class Main extends Activity implements SurfaceHolder.Callback {
    private SurfaceView surfaceView;
    private MediaPlayer mediaPlayer;
    private EditText urlInput;
    private Button playButton;
    private FrameLayout rootLayout;
    private boolean isPlaying = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        rootLayout = new FrameLayout(this);
        rootLayout.setBackgroundColor(Color.parseColor("#0F0F0F"));
        rootLayout.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        surfaceView = new SurfaceView(this);
        surfaceView.setLayoutParams(new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));
        surfaceView.setBackgroundColor(Color.BLACK);
        surfaceView.getHolder().addCallback(this);

        LinearLayout controls = new LinearLayout(this);
        controls.setOrientation(LinearLayout.VERTICAL);
        controls.setGravity(Gravity.CENTER | Gravity.BOTTOM);
        controls.setPadding(20, 20, 20, 80);

        urlInput = new EditText(this);
        urlInput.setHint("أضف رابط البث هنا...");
        urlInput.setHintTextColor(Color.parseColor("#AAAAAA"));
        urlInput.setTextColor(Color.WHITE);
        urlInput.setBackgroundColor(Color.parseColor("#1A1A1A"));
        urlInput.setPadding(20, 20, 20, 20);
        urlInput.setTextSize(16);
        urlInput.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
        urlInput.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        playButton = new Button(this);
        playButton.setText("تشغيل البث");
        playButton.setTextColor(Color.WHITE);
        playButton.setBackgroundColor(Color.parseColor("#1DB954"));
        playButton.setPadding(30, 20, 30, 20);
        playButton.setTextSize(18);
        playButton.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        playButton.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        playButton.setGravity(Gravity.CENTER);

        controls.addView(urlInput);
        controls.addView(playButton);

        rootLayout.addView(surfaceView);
        rootLayout.addView(controls);

        setContentView(rootLayout);

        mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioStreamType(android.media.AudioManager.STREAM_MUSIC);

        playButton.setOnClickListener(v -> {
            String url = urlInput.getText().toString().trim();
            if (url.isEmpty()) {
                Toast.makeText(this, "الرجاء إدخال رابط البث", Toast.LENGTH_SHORT).show();
                return;
            }
            if (isPlaying) {
                mediaPlayer.stop();
                mediaPlayer.reset();
                isPlaying = false;
                playButton.setText("تشغيل البث");
                playButton.setBackgroundColor(Color.parseColor("#1DB954"));
                return;
            }
            try {
                mediaPlayer.setDataSource(url);
                mediaPlayer.setDisplay(surfaceView.getHolder());
                mediaPlayer.prepareAsync();
                mediaPlayer.setOnPreparedListener(mp -> {
                    mediaPlayer.start();
                    isPlaying = true;
                    playButton.setText("إيقاف البث");
                    playButton.setBackgroundColor(Color.parseColor("#B71C1C"));
                });
                mediaPlayer.setOnErrorListener((mp, what, extra) -> {
                    Toast.makeText(Main.this, "خطأ في تشغيل البث", Toast.LENGTH_SHORT).show();
                    return true;
                });
            } catch (IOException e) {
                Toast.makeText(this, "رابط غير صالح", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void surfaceCreated(SurfaceHolder holder) {
        if (mediaPlayer != null) {
            mediaPlayer.setDisplay(holder);
        }
    }

    @Override
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {}

    @Override
    public void surfaceDestroyed(SurfaceHolder holder) {}

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
    }
}