package com.dass.dassapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.TextView;
import android.widget.Toast;

public class MyProfileActivity extends AppCompatActivity
{
    String username, password;
    TextView tv_username, tv_password, tv_my_token;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_profile);
        setTitle("Surakshit Yatra");
        preferences = PreferenceManager.getDefaultSharedPreferences(MyProfileActivity.this);
        editor = preferences.edit();
        preferences = PreferenceManager.getDefaultSharedPreferences(MyProfileActivity.this);
        tv_username = findViewById(R.id.tv_my_profile_username);
        tv_password = findViewById(R.id.tv_my_profile_password);
        String savedUsername = preferences.getString("username", "");
        String savedPassword = preferences.getString("password", "");
        tv_username.setText(savedUsername);
        tv_password.setText(savedPassword);
        tv_my_token = findViewById(R.id.tv_my_profile_token);
        Intent i = getIntent();
        username = i.getStringExtra("username");
        password = i.getStringExtra("password");   //to pass the data from 1 activity to another
        tv_username.setText(username);
        tv_password.setText(password);

       tv_my_token.setText(preferences.getString("token", ""));

       Toast.makeText(MyProfileActivity.this, username + " " + password, Toast.LENGTH_SHORT).show();
    }
}
