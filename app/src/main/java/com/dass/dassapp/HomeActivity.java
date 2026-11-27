package com.dass.dassapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Toast;
import com.google.android.material.tabs.TabLayout;

public class HomeActivity extends AppCompatActivity
{
    String username,username1,password;
    boolean doubletap = false;
    SharedPreferences preferences;          //stored data temporary until we cannot unistall our app or update it
    SharedPreferences.Editor editor;
    ViewPagerAdapter viewPagerAdapter;
    TabLayout tabLayout;
    ViewPager viewPager;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        preferences = PreferenceManager.getDefaultSharedPreferences(HomeActivity.this);
        editor = preferences.edit();
        tabLayout = findViewById(R.id.tablayout);
        viewPager = findViewById(R.id.viewpager);
        Intent intent = getIntent();
        username1 = intent.getStringExtra("username");
        password = intent.getStringExtra("password");
        viewPagerAdapter = new ViewPagerAdapter(getSupportFragmentManager());
        viewPagerAdapter.addFragment(new ChatsFragment(),"Google Maps");
        viewPagerAdapter.addFragment(new CallsFragment(),"Podcast");
        viewPagerAdapter.addFragment(new GoogleAssistantFragment(),"Virtual Assistant");
        viewPager.setAdapter(viewPagerAdapter);
        tabLayout.setupWithViewPager(viewPager);
        preferences = getSharedPreferences("Prefs",MODE_PRIVATE);
        boolean isFirstTime = preferences.getBoolean("firsttime",true);
        if(isFirstTime)
        {
            welcome();
        }
        setTitle("Surakshit Yatra");
    }
    private void welcome()
    {
        AlertDialog.Builder ad = new AlertDialog.Builder(HomeActivity.this);
        ad.setTitle("Surakshit Yatra");
        ad.setMessage("Welcome to Surakshit Yatra !!");
        ad.setPositiveButton("Thank You", new DialogInterface.OnClickListener()
        {
            @Override
            public void onClick(DialogInterface dialog, int which)
            {
                dialog.cancel();
            }
        }).create().show();
        editor = preferences.edit();
        editor.putBoolean("firsttime",false).commit();
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu)
    {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate( R.menu.menu_home,menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item)
    {
        if(item.getItemId() == R.id.menu_home_my_profile)
        {
            Toast.makeText(HomeActivity.this,"My Profile Item is Clicked",Toast.LENGTH_SHORT).show();
            Intent i = new Intent(HomeActivity.this,MyProfileActivity.class);
            i.putExtra("username",username1);
            i.putExtra("password",password);
            startActivity(i);
        }
        else if (item.getItemId() == R.id.menu_home_contact_us)
        {
            Toast.makeText(HomeActivity.this,"My SMS Telephony Item is Clicked",Toast.LENGTH_SHORT).show();
            Intent i = new Intent(HomeActivity.this,ContactUsActivity.class);
            startActivity(i);
        }
        else if (item.getItemId() == R.id.menu_home_about)
        {
            Toast.makeText(HomeActivity.this,"My About Us Item is Clicked",Toast.LENGTH_SHORT).show();
            Intent i = new Intent(HomeActivity.this,AboutUsActivity.class);
            startActivity(i);
        }
      else if (item.getItemId() == R.id.menu_home_bluetooth)
        {
            Toast.makeText(HomeActivity.this,"Bluetooth",Toast.LENGTH_SHORT).show();
            Intent i = new Intent(HomeActivity.this,BluetoothActivity.class);
            startActivity(i);
        }
      else if (item.getItemId() == R.id.menu_home_logout)
        {
            AlertDialog.Builder ad = new AlertDialog.Builder(HomeActivity.this);
            ad.setTitle("Logout");
            ad.setMessage("You will be returned to the login screen");
            ad.setPositiveButton("Cancel", new DialogInterface.OnClickListener()
            {
                @Override
                public void onClick(DialogInterface dialog, int which)
                {
                   dialog.cancel();

                }
            });
            ad.setNegativeButton("Logout", new DialogInterface.OnClickListener()
            {
                @Override
                public void onClick(DialogInterface dialog, int which)
                {
                    Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
                    editor.putBoolean("Login",false).commit();
                    startActivity(intent);
                    finish();
                }
            }).create().show();
        }
      return true;
    }
    @Override
    public void onBackPressed()
    {
        if(doubletap)
        {
            super.onBackPressed();
        }
        else
        {
            Toast.makeText(HomeActivity.this,"Press again to exit",Toast.LENGTH_SHORT).show();
            doubletap = true;
            Handler h = new Handler();
            h.postDelayed(new Runnable()
            {
                @Override
                public void run() {
                    doubletap=false;
                }
            },2000);
        }
    }
}