package com.mk.radio;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.media.MediaTimestamp;
import android.os.IBinder;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

public class MusicService extends Service {

    private MediaPlayer mediaPlayer;
    private NotificationManager notificationManager;
    private static final String CHANNEL_ID = "RadioPlaybackChannel";
    private static final int NOTIFICATION_ID = 1;

    @Override
    public void onCreate() {
        super.onCreate();
        notificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        createNotificationChannel();
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        // Wir prüfen, ob eine URL im Intent übergeben wurde
        String url = intent.getStringExtra("STREAM_URL");
        if (url != null) {
            startStream(url);
        }
        // Die Service-Operation fortsetzen, selbst wenn die Activity beendet wird
        return START_STICKY;
    }

    private void createNotificationChannel() {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            NotificationChannel serviceChannel = new NotificationChannel(
                    CHANNEL_ID,
                    "Radio Player Channel",
                    NotificationManager.IMPORTANCE_LOW
            );
            notificationManager.createNotificationChannel(serviceChannel);
        }
    }


    private void startStream(String url) {
        if (mediaPlayer == null) {
            mediaPlayer = new MediaPlayer();
        }
        try {
            mediaPlayer.reset();
            mediaPlayer.setDataSource(url);

            // Set Listener für erfolgreiche Vorbereitung (Async)
            mediaPlayer.setOnPreparedListener(mp -> {
                mp.start();
                Log.d("MusicService", "Stream erfolgreich im Service gestartet (Async): " + url);

                // Benachrichtigung erstellen, um den Service im Vordergrund zu halten
                Notification notification = buildNotification();
                startForeground(NOTIFICATION_ID, notification);
            });

            // Set Listener für Fehler
            mediaPlayer.setOnErrorListener((mp, what, extra) -> {
                Toast.makeText(getApplicationContext(),"error "+ what + ", Extra: " + extra, Toast.LENGTH_LONG).show();
                Log.e("MusicService", "Fehler beim Stream-Start (Async): " + what + ", Extra: " + extra);
                // Service stoppen, wenn der Stream fehlschlägt
                stopSelf();
                return true; // Signalisiert, dass der Fehler behandelt wurde
            });

            mediaPlayer.prepareAsync();
            Log.e("MusicService", "async done");

        } catch (Exception e) {
            Log.e("MusicService", "Fehler beim Vorbereiten des Streams: " + e.getMessage());
        }
    }

    // Methode, die aus der Activity aufgerufen wird, um zu stoppen
    public void stopPlayback() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.reset();
            mediaPlayer = null;

            // Service stoppen und Benachrichtigung entfernen
            stopSelf();
            Log.d("MusicService", "Stream gestoppt und Service beendet.");
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        // Wir verwenden keine Binding-Methode für diesen einfachen Fall
        return null;
    }

    private Notification buildNotification() {
        // Einfache Benachrichtigung, um den Foreground Service zu signalisieren
        return new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("Radio Player läuft")
                .setContentText("Aktueller Stream wird abgespielt.")
                .setSmallIcon(android.R.drawable.ic_media_play) // Standard-Icon
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .build();
    }
}