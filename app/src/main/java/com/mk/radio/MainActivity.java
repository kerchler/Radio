package com.mk.radio; // Dein Paket

import static android.view.View.INVISIBLE;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.util.Log;
import android.widget.GridView;
import android.widget.ImageButton;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity implements Runnable {
    //  r /home/me/AndroidStudioProjects/Radio/app/build/outputs/apk/debug/app-debug.apk
    /// home/me/StudioProjects/webradio-deletion_scheduled-47135305/app/build/outputs/apk/release
    ArrayList<Station> stationList = new ArrayList<>(Arrays.asList(
            new Station(R.drawable.dronezone, "Drone Zone", "SomaFM", "San Francisco", "https://ice2.somafm.com/dronezone-128-mp3"),
            new Station(R.drawable.psitrance, "Chillout", "Psyradio", "Stockholm", "http://streamer.psyradio.org:8020/;listen.mp3"),
            new Station(R.drawable.bluemars, "Echoes of Bluemars", "Echoes of Bluemars", "", "http://streams.echoesofbluemars.org:8000/bluemars"),

            new Station(R.drawable.groove, "Groove Salad", "SomaFM", "San Francisco", "https://ice2.somafm.com/groovesalad-128-mp3"),
            new Station(R.drawable.str, "STR - Space Travel Radio", "Space Travel Radio", "D", "http://spacetravelradio.de:1701/stream/2/"),
            new Station(R.drawable.deepspaceone, "Deep Space One", "SomaFM", "San Francisco", "https://ice2.somafm.com/deepspaceone-128-mp3"),
            new Station(R.drawable.darkzone, "Dark Zone", "SomaFM", "San Francisco", "https://ice2.somafm.com/darkzone-128-mp3"),
            new Station(R.drawable.gsclassic400, "Groove Salad Classic", "SomaFM", "San Francisco", "https://ice2.somafm.com/gsclassic-128-mp3"),
            new Station(R.drawable.fluxelecchill, "Electronic Chillout", "FluxFM", "Berlin", "https://57-129-32-195-8097a5.sfn.edge-ovh-de1.streams.radiosphere.io/557b7263-9216-46b5-a813-a156ffbc9acb/channels/aa1a53ce-7743-444d-a0b9-115ba01c7321/stream.mp3?source=radiode"),
            new Station(R.drawable.n5md256, "n5MD", "SomaFM", "San Francisco", "https://ice2.somafm.com/n5md-128-mp3"),
            new Station(R.drawable.electroflux, "ElectroFlux", "FluxFM", "Berlin", "https://57-129-32-195-8097a5.sfn.edge-ovh-de1.streams.radiosphere.io/557b7263-9216-46b5-a813-a156ffbc9acb/channels/f23a377e-0fcb-4503-8ac2-fb08f45578db/stream.mp3?source=radiode"),
            new Station(R.drawable.somaspace, "Space Station", "SomaFM", "San Francisco", "https://ice2.somafm.com/spacestation-128-mp3"),
            new Station(R.drawable.synphaera400, "Synphaera Radio", "SomaFM", "San Francisco", "https://ice2.somafm.com/synphaera-128-mp3"),
            new Station(R.drawable.defcon400, "DEFCON", "SomaFM", "San Francisco", "https://ice2.somafm.com/defcon-128-mp3"),
            new Station(R.drawable.doomed, "Doomed", "SomaFM", "San Francisco", "https://ice2.somafm.com/doomed-128-mp3"),

            new Station(R.drawable.orange, "ORANGE 94.0", "ORANGE 94.0", "", "https://securestream.o94.at/live.mp3"),
            new Station(R.drawable.proton, "Proton - Das freie Radio", "Proton", "Dornbirn", "http://www.radioproton.at:8000/proton"),
            new Station(R.drawable.freistadt, "Radius 106,6", "Radius 106,6", "Freistadt", "https://develop.servus.at:8443/radius"),
            new Station(R.drawable.fm4, "FM4", "FM4", "", "https://orf-live.ors-shoutcast.at/fm4-q1a"),
            new Station(R.drawable.oe1, "Ö1", "Ö1", "", "https://orf-live.ors-shoutcast.at/oe1-q2a"),
            new Station(R.drawable.garden, "Hippie Trippy Garden Pretty", "FluxFM", "Berlin", "https://fluxfm.streamabc.net/flx-event02-mp3-128-5288342?sABC=6499o7ss%230%23sr6642pp0sso70psn18o1112qq5912n2%23enqvbqr&aw_0_1st.playerid=radiode&amsparams=playerid:radiode;skey:1687795711"),
            new Station(R.drawable.galway, "Galway Bay 95.8 FM", "Galway Bay", "", "https://gbfm.tibus.stream/stream1-mp3"),
            new Station(R.drawable.x, "Radio X London", "Radio X", "", "https://media-ssl.musicradio.com/RadioXLondonMP3"),
            new Station(R.drawable.thistl, "Thistle Radio", "SomaFM", "San Francisco", "https://ice2.somafm.com/thistle-128-mp3"),
            new Station(R.drawable.lush, "Lush", "SomaFM", "San Francisco", "https://ice2.somafm.com/lush-128-mp3"),
            new Station(R.drawable.deltaindi, "Indie", "delta radio", "Kiel", "https://deltaradio.streamabc.net/regc-deltaindie-mp3-128-3941164?sABC=66s95r87%230%23706n3n9p398948r5n6ps21p1n86r0q7s%23enqvbqr&aw_0_1st.playerid=radiode&amsparams=playerid:radiode;skey:1727618695"),
            new Station(R.drawable.poptron, "PopTron", "SomaFM", "San Francisco", "https://ice2.somafm.com/poptron-128-mp3"),
            new Station(R.drawable.hitradio, "Alternative Rock", "HitsRadio", "USA", "https://playerservices.streamtheworld.com/api/livestream-redirect/977_ALTERN.mp3"),
            new Station(R.drawable.indiepop, "Indie Pop Rocks!", "SomaFM", "San Francisco", "https://ice2.somafm.com/indiepop-128-mp3"),
            new Station(R.drawable.delta_alternative, "Alternative", "delta radio", "Kiel", "https://regiocast.streamabc.net/regc-deltaalternative-mp3-128-3218559?sABC=6499o3r9%230%23sr6642pp0sso70psn18o1112qq5912n2%23enqvbqr&aw_0_1st.playerid=radiode&amsparams=playerid:radiode;skey:1687794665"),

            new Station(R.drawable.rockfm, "Alternative Rock", "RockFM", "D", "https://radio21.streamabc.net/radio21-alternativerock-mp3-256-9941142?sABC=6700s913%230%23o096s2481qs386p4rp098835sq7sn3np%23enqvbqr&aw_0_1st.playerid=radiode&amsparams=playerid:radiode;skey:1728117011"),
            new Station(R.drawable.u80s, "Underground 80s", "SomaFM", "San Francisco", "https://ice2.somafm.com/u80s-128-mp3"),
            new Station(R.drawable.deltahardrock, "Hard Rock & Heavy Metal", "delta radio", "Kiel", "https://deltaradio.streamabc.net/regc-deltahardheavy-mp3-128-4714362?sABC=67o5p022%230%232748042r5ro4p39518s6on91s5q0614n%23enqvbqr&aw_0_1st.playerid=radiode&amsparams=playerid:radiode;skey:1739964450"),
            new Station(R.drawable.punksfm, "Punk", "12punks.FM", "Köln", "https://rautemusik.stream17.radiohost.de/12punks?ref=radiode&_art=dD0xNzQzODM5NTE1JmQ9MTNjMjI3MmZhNzY4M2RmMThlNjg"),
            new Station(R.drawable.metal, "Metal Detector", "SomaFM", "San Francisco", "https://ice2.somafm.com/metal-128-mp3"),

            new Station(R.drawable.thetrip, "The Trip", "SomaFM", "San Francisco", "https://ice2.somafm.com/thetrip-128-mp3"),
            new Station(R.drawable.evosoniclive, "Electro", "Evosonic", "Berlin", "https://stream4.themediasite.co.uk:8266/stream "),
            new Station(R.drawable.hirschelek, "Electronic Channel", "Hirschmilch", "Hamburg", "https://hirschmilch.de:7001/electronic.mp3"),

            new Station(R.drawable.hirschpsy, "Psytrance Channel", "Hirschmilch", "Hamburg", "https://hirschmilch.de:7001/psytrance.mp3"),

            new Station(R.drawable.jointradiobeat, "Electro", "Joint Radio Beat", "Tel Aviv", "http://radio.jointil.net:9986/stream/1/"),
            new Station(R.drawable.psitrance, "Progressive", "Psyradio", "Stockholm", "http://streamer.psyradio.org:8010/stream/1/"),
            new Station(R.drawable.hirschprog, "Progressive Channel", "Hirschmilch", "Hamburg", "https://hirschmilch.de:7001/progressive.mp3"),
            new Station(R.drawable.rautemusik, "Techno", "RauteMusik", "D", "https://streams.rautemusik.fm/techno/mp3-192?ref=liveradio"),
            new Station(R.drawable.mdh, "House", "MoveDaHouse", "UK", "https://uk7.internet-radio.com/proxy/movedahouse?mp=//stream"),
            new Station(R.drawable.hirschmilchtechno, "Techno Channel", "Hirschmilch", "Hamburg", "https://hirschmilch.de:7001/techno.mp3"),
            new Station(R.drawable.trancepulse, "TrancePulse Dublin", "TrancePulse", "", "https://stream.trance.ie/mp3"),
            new Station(R.drawable.onemixlogo, "Trance", "1 Mix Radio", "GB", "https://fr2.1mix.co.uk:8000/320"),
            new Station(R.drawable.technoloversvocaltrance, "Vocal Trance", "TechnoLovers", "Köln", "https://0nlineradio.stream42.radiohost.de/technolovers-vocal-trance")
    ));
    private GridView gridView;

    private AudioManager audioManager;

    static boolean isPlaying = false;

    static long nextTouchtime = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        boolean isPanel = new File("/sdcard/DCIM/webradio/panel").exists();
        int numcolums = 1;
        super.onCreate(savedInstanceState);
        if (isPanel) {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
            getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

            numcolums = 2;
        } else {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        }
//        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_main);
        gridView = findViewById(R.id.idGVcourses);
        gridView.setNumColumns(numcolums);
        GridViewAdapter adapter = new GridViewAdapter(this, stationList);
        gridView.setAdapter(adapter);
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (stationList.get(position).isActive()) {
                    stationList.get(position).setActive(false);
                    stopStream();
                } else {
                    stationList.stream().forEach(s -> s.setActive(false));
                    stationList.get(position).setActive(true);
                    startStream(stationList.get(position).getUrl());
                    Log.d("MainActivity", "onclick: " + position);
                }
            }
        });
        ImageButton btnLauter = findViewById(R.id.btnLauter);
        ImageButton btnLeiser = findViewById(R.id.btnLeiser);
        audioManager = (AudioManager) getSystemService(Context.AUDIO_SERVICE);
        if (!isPanel) {
            btnLauter.setVisibility(INVISIBLE);
            btnLeiser.setVisibility(INVISIBLE);
        } else {
            btnLauter.setOnTouchListener(new View.OnTouchListener() {
                                             @Override
                                             public boolean onTouch(View view, MotionEvent motionEvent) {
                                                 long t = System.currentTimeMillis();
                                                 if(t>nextTouchtime ) {
                                                     audioManager.adjustVolume(
                                                             AudioManager.ADJUST_RAISE, AudioManager.FLAG_PLAY_SOUND | AudioManager.FLAG_SHOW_UI
                                                     );
                                                     nextTouchtime = t + 200;
                                                 }
                                                 return false;
                                             }
                                         }
            );


            btnLeiser.setOnTouchListener(new View.OnTouchListener() {
                                             @Override
                                             public boolean onTouch(View view, MotionEvent motionEvent) {
                                                 long t = System.currentTimeMillis();
                                                 if(t>nextTouchtime ) {
                                                     audioManager.adjustVolume(
                                                             AudioManager.ADJUST_LOWER, AudioManager.FLAG_PLAY_SOUND | AudioManager.FLAG_SHOW_UI
                                                     );
                                                     nextTouchtime = t + 200;
                                                 }
                                                 return false;
                                             }
                                         }
            );
            new Thread(this).start();
        }

    }

    private void startStream(String url) {
        Intent serviceIntent = new Intent(this, MusicService.class);
        serviceIntent.putExtra("STREAM_URL", url);
        // Startet den Service im Vordergrund
        startService(serviceIntent);
        isPlaying = true;
        Log.d("MainActivity", "Service gestartet für URL: " + url);
    }

    /**
     * Stoppt den Service.
     */
    private void stopStream() {
        Intent serviceIntent = new Intent(this, MusicService.class);
        stopService(serviceIntent);
        isPlaying = false;
        Log.d("MainActivity", "Service beendet.");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Stoppt den Service, wenn die Activity komplett geschlossen wird
        stopStream();
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(120000);
                if (!MainActivity.isPlaying) {
                    Log.d("MainActivity", "ping.");
                    MediaPlayer mm = MediaPlayer.create(MainActivity.this, R.raw.w20a);
                    mm.setVolume(0.73f, 0.73f);
                    mm.start();
                    Thread.sleep(3100);
                    mm.stop();
                    mm.release();
                }
            } catch (InterruptedException e) {

            }
        }
    }
}