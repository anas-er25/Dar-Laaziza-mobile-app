package com.restaut.app.utils;

import android.app.Application;
import android.content.Context;

public class ApplicationController extends Application {

    private static Context context;
    private MediaController mediaController;

    @Override
    public void onCreate() {
        super.onCreate();
        context = getApplicationContext();

        // Initialiser le contrôleur média
        mediaController = MediaController.getInstance(context);

        // Démarrer la musique automatiquement
        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                mediaController.startMusic();
            }
        }, 1000); // Délai de 1 seconde pour le démarrage
    }

    @Override
    public void onTerminate() {
        // Arrêter la musique quand l'application se termine
        if (mediaController != null) {
            mediaController.stopMusic();
        }
        super.onTerminate();
    }

    public static Context getAppContext() {
        return context;
    }
}