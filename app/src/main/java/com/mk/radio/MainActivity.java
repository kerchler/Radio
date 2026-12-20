package com.mk.radio; // Dein Paket

import androidx.appcompat.app.AppCompatActivity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.util.Log;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    // Checkboxes für die Auswahl der Stream-Quelle
    private CheckBox checkboxOriginal;
    private CheckBox checkboxChillout;
    private CheckBox checkboxAmbient;

    // Die verfügbaren Stream-URLs
    private static final String[] STREAM_URLS = {
        "https://streams.rautemusik.fm/techno/mp3-192?ref=liveradio", // Original
        "https://ice2.somafm.com/spacestation-128-mp3", // Chillout
        "https://hirschmilch.de:7001/progressive.mp3" // Ambient
    };

    // Array der Checkboxen zur einfachen Handhabung
    private CheckBox[] streamCheckboxes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); 

        // Initialisierung der Checkboxes
        checkboxOriginal = findViewById(R.id.checkboxOriginal);
        checkboxChillout = findViewById(R.id.checkboxChillout);
        checkboxAmbient = findViewById(R.id.checkboxAmbient);
        
        streamCheckboxes = new CheckBox[]{
            checkboxOriginal, 
            checkboxChillout, 
            checkboxAmbient
        };
        
        // Setze Listener für jede Checkbox
        for (CheckBox cb : streamCheckboxes) {
            // Übergeben des geklickten View-Objekts 'cb' an die Handler-Methode
            cb.setOnClickListener(v -> handleSelection((CheckBox) v));
        }
    }

    /**
     * Methode zur Verwaltung der exklusiven Auswahl (Mutual Exclusion).
     * Wird aufgerufen, wenn eine Checkbox geklickt wird.
     * @param clickedCheckbox Die CheckBox, die gerade geklickt wurde.
     */
    private void handleSelection(CheckBox clickedCheckbox) {
        // 1. Exklusivität erzwingen: Alle Checkboxes deaktivieren
        for (CheckBox cb : streamCheckboxes) {
            // Setze jede Box auf false, wenn sie NICHT die gerade geklickte Box ist
            if (cb != clickedCheckbox) { 
                cb.setChecked(false);
            }
        }

        // 2. Prüfen, ob überhaupt eine Checkbox ausgewählt ist (die gerade geklickte)
        if (!clickedCheckbox.isChecked()) {
            // Wenn die Checkbox wieder deaktiviert wurde (z.B. durch erneutes Klicken), Stream stoppen
            stopStream();
            return;
        }
        
        // 3. Bestimmen, welcher Index ausgewählt wurde
        int selectedIndex = -1;
        for (int i = 0; i < streamCheckboxes.length; i++) {
            if (streamCheckboxes[i] == clickedCheckbox) {
                selectedIndex = i;
                break;
            }
        }
        
        if (selectedIndex != -1) {
            // 4. Stream starten (über den Service)
            String urlToPlay = STREAM_URLS[selectedIndex];
            startStream(urlToPlay);
        }
    }
    
    /**
     * Startet den Service und übergibt die URL.
     */
    private void startStream(String url) {
        Intent serviceIntent = new Intent(this, MusicService.class);
        serviceIntent.putExtra("STREAM_URL", url);
        
        // Startet den Service im Vordergrund
        startService(serviceIntent);
        Log.d("MainActivity", "Service gestartet für URL: " + url);
    }

    /**
     * Stoppt den Service.
     */
    private void stopStream() {
        Intent serviceIntent = new Intent(this, MusicService.class);
        stopService(serviceIntent);
        Log.d("MainActivity", "Service beendet.");
    }


    @Override
    protected void onPause() {
        super.onPause();
        // Wir tun hier NICHTS! Der Service kümmert sich um das Weiterlaufen.
        Log.d("MainActivity", "App pausiert. Audio sollte im Service weiterlaufen.");
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Wenn wir zurückkommen, ist der Service bereits im Hintergrund lief.
        // Wir brauchen hier keine zusätzliche Logik, solange der Service läuft.
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Stoppt den Service, wenn die Activity komplett geschlossen wird
        stopStream();
    }
}