package com.exo.arabicplayer;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.ui.PlayerView;

public class Main extends Activity {
    private ExoPlayer player;
    private PlayerView playerView;
    private EditText urlInput;
    private Button playButton;
    private FrameLayout rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        rootLayout = new FrameLayout(this);
        rootLayout.setBackgroundColor(Color.parseColor("#0F0F0F"));
        rootLayout.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        playerView = new PlayerView(this);
        playerView.setLayoutParams(new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));
        playerView.setBackgroundColor(Color.BLACK);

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

        rootLayout.addView(playerView);
        rootLayout.addView(controls);

        setContentView(rootLayout);

        player = new ExoPlayer.Builder(this).build();
        playerView.setPlayer(player);

        playButton.setOnClickListener(v -> {
            String url = urlInput.getText().toString().trim();
            if (url.isEmpty()) {
                Toast.makeText(this, "الرجاء إدخال رابط البث", Toast.LENGTH_SHORT).show();
                return;
            }
            MediaItem mediaItem = MediaItem.fromUri(url);
            player.setMediaItem(mediaItem);
            player.prepare();
            player.play();
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (player != null) {
            player.release();
        }
    }
}