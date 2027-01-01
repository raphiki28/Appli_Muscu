package com.raphiki28.applimuscu;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.os.Build;
import android.os.Bundle;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    // Canal "fin de repos" créé côté Android pour imposer une vibration forte
    // (le module de notifications ne permet pas de choisir le motif de vibration).
    public static final String CANAL_REPOS = "repos_alerte";

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        creerCanalRepos();
    }

    private void creerCanalRepos() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return;
        NotificationManager nm = getSystemService(NotificationManager.class);
        if (nm == null || nm.getNotificationChannel(CANAL_REPOS) != null) return;
        NotificationChannel canal = new NotificationChannel(CANAL_REPOS, "Fin du repos", NotificationManager.IMPORTANCE_HIGH);
        canal.setDescription("Alerte de fin de repos pendant la séance : son et vibration");
        canal.enableVibration(true);
        canal.setVibrationPattern(new long[]{0, 700, 250, 700, 250, 700});
        canal.setSound(RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION),
                new AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_NOTIFICATION)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build());
        canal.setLockscreenVisibility(android.app.Notification.VISIBILITY_PUBLIC);
        nm.createNotificationChannel(canal);
    }
}
