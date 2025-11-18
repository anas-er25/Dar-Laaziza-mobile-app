package com.restaut.app.utils;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;

import com.restaut.app.R;

public class MediaController {
    private static MediaController instance;
    private MediaPlayer mediaPlayer;
    private Context context;
    private boolean isPrepared = false;

    private MediaController(Context context) {
        this.context = context.getApplicationContext();
        initializeMediaPlayer();
    }

    public static synchronized MediaController getInstance(Context context) {
        if (instance == null) {
            instance = new MediaController(context);
        }
        return instance;
    }

    private void initializeMediaPlayer() {
        try {
            mediaPlayer = MediaPlayer.create(context, R.raw.song);
            if (mediaPlayer != null) {
                mediaPlayer.setLooping(true); // Répéter en boucle
                mediaPlayer.setVolume(0.7f, 0.7f); // Volume à 70%

                mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mp) {
                        isPrepared = true;
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void startMusic() {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                if (mediaPlayer != null && !mediaPlayer.isPlaying() && isPrepared) {
                    mediaPlayer.start();
                }
            }
        });
    }

    public void pauseMusic() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        }
    }

    public void resumeMusic() {
        if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
            mediaPlayer.start();
        }
    }

    public void stopMusic() {
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
            mediaPlayer = null;
            isPrepared = false;
            instance = null;
        }
    }

    public boolean isPlaying() {
        return mediaPlayer != null && mediaPlayer.isPlaying();
    }

    public void setVolume(float volume) {
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(volume, volume);
        }
    }
}