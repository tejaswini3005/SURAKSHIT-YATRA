package com.dass.dassapp;

import androidx.fragment.app.FragmentActivity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.location.Location;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MyLocationActivity extends FragmentActivity implements OnMapReadyCallback
{
    private GoogleMap mMap;

    private double YourDestinationLatitude = 34.052235;
    private double YourDestinationLongitude = -118.243683;
    private double yourCurrentLatitude = 34.000000;
    private double yourCurrentLongitude = -118.000000;

    private double YourSpeedInKmph = 15.0;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_location);
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap)
    {
        mMap = googleMap;
        LatLng destination = new LatLng(YourDestinationLatitude, YourDestinationLongitude);
        mMap.addMarker(new MarkerOptions().position(destination).title("Destination"));
        mMap.moveCamera(CameraUpdateFactory.newLatLng(destination));

        // Calculate the distance to the destination (in meters)
        float[] results = new float[1];
        Location.distanceBetween(
                destination.latitude, destination.longitude,
                yourCurrentLatitude, yourCurrentLongitude,
                results
        );
        double distanceInKilometers = results[0] / 1000.0; // Convert to kilometers

       /* // Calculate the time delay for the alarm (3 hours - estimated time)
        long delayMillis = (long) (3 * 60 * 60 * 1000) - (long) (distanceInKilometers * YourSpeedInKmph);*/

      // Calculate the time delay for the alarm (10 minutes - 600,000 milliseconds)
        long delayMillis = 2 * 60 * 1000; // 2 minutes in milliseconds

       // setAlarm(delayMillis);
    }

  /*  private void setAlarm(long delayMillis)
    {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable()
        {
            @Override
            public void run()
            {
                startAlarmService();
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable()
                {
                    @Override
                    public void run() {
                        stopAlarmService();
                    }
                }, 2 * 60 * 1000); // 5 minutes in milliseconds
            }
        }, delayMillis);
    }
    private void startAlarmService()
    {
        Intent intent = new Intent(this, AlarmService.class);
        startService(intent);
    }
    private void stopAlarmService()
    {
        Intent intent = new Intent(this, AlarmService.class);
        stopService(intent);
    }*/
}
