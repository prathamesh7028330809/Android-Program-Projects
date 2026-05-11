package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.PowerManager;
import android.telephony.SmsManager;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

public class MainActivity extends AppCompatActivity {

    private PowerManager.WakeLock wakeLock = null;

    Timer timer,timer1;
    MyTimerTask myTimerTask;
    MyTimerTaskfast myTimerTaskfast;

    GPSTracker gps;

    int Detectval=0;
    int oldVolume=0;
    String Mobileno="";

    String latitudestr = "";
    String longitudestr = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button b1 = (Button) findViewById(R.id.button1);
        Button b2 = (Button) findViewById(R.id.button2);
        Button b4 = (Button) findViewById(R.id.button4);
        Button b5 = (Button) findViewById(R.id.button5);

        SharedPreferences sh = getSharedPreferences("MySharedPref", MODE_APPEND);
        Mobileno = sh.getString("Mobileno", "");

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                finish();
                System.exit(0);

            }
        });

        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                startActivity(new Intent(MainActivity.this, Setcontact.class));


            }
        });



        b4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //String mess="MY Location="+latitudestr+"-"+longitudestr;
                String mess = "I am in trouble http://maps.google.com/maps?q=" + latitudestr + "," +longitudestr;

                onSend(getBaseContext(),Mobileno,mess);
                Toast.makeText(getApplicationContext(), "Message Send", Toast.LENGTH_LONG).show();

            }
        });

        b5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                startActivity(new Intent(MainActivity.this, emergency.class));


            }
        });

        timer = new Timer();
        timer1 = new Timer();
        myTimerTask = new MyTimerTask();
        myTimerTaskfast = new MyTimerTaskfast();
        timer.schedule(myTimerTask, 15000, 15000);

        timer1.schedule(myTimerTaskfast, 1000, 1000);
    }


    public void getDetectval() {
        AudioManager audioManager = (AudioManager) getSystemService(Context.AUDIO_SERVICE);
        int currentVolume = audioManager.getStreamVolume(AudioManager.STREAM_MUSIC);
        if(oldVolume!=currentVolume)
        {
            Detectval=Detectval+1;
            oldVolume=currentVolume;
            if(Detectval>=3) {
                Detectval=0;
                //String mess="Help Me MY Location="+latitudestr+"-"+longitudestr;
                String mess = "I am in trouble http://maps.google.com/maps?q=" + latitudestr + "," +longitudestr;
                onSend(getBaseContext(),Mobileno,mess);
                Toast.makeText(getApplicationContext(), "Message Send", Toast.LENGTH_LONG).show();
            }
        }
        else
        {
            Detectval=0;
        }

    }

    public void getlocval()
    {

        gps = new GPSTracker(this);

        if(gps.canGetLocation()){

            double latitude = gps.getLatitude();
            double longitude = gps.getLongitude();



            Toast.makeText(getApplicationContext(), "Location- \nLat: " + latitude + "\nLong: " + longitude+",\n ", Toast.LENGTH_LONG).show();

             latitudestr = Double.toString(latitude);
             longitudestr = Double.toString(longitude);




        }else{

            gps.showSettingsAlert();
        }
    }


    class MyTimerTask extends TimerTask {

        @Override
        public void run() {

            runOnUiThread(new Runnable(){

                @Override
                public void run() {
                    getlocval();


                }});
        }

    }

    class MyTimerTaskfast extends TimerTask {

        @Override
        public void run() {

            runOnUiThread(new Runnable(){

                @Override
                public void run() {
                    getDetectval();


                }});
        }

    }

    public void onSend(Context context,String phoneNumber,String smsBody) {

        try {
            SmsManager smsManager = SmsManager.getDefault();
            smsManager.sendTextMessage(phoneNumber, null, smsBody, null, null);
        } catch (Exception e) {
            Toast.makeText(context,
                    "SMS faild, please try again later!",
                    Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }

    }







}