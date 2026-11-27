package com.dass.dassapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class LoginActivity extends AppCompatActivity
{
    ImageView img_logo;
    EditText et_username,et_password;
    CheckBox chk_show_hide;
    Button btn_login;
    TextView tv_new_user;
    SharedPreferences preferences;          //stored data temporary until we cannot unistall our app or update it
    SharedPreferences.Editor editor;        //helps to modify the data

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        setTitle("Login Here");
        preferences = PreferenceManager.getDefaultSharedPreferences(LoginActivity.this);
        editor = preferences.edit();
        String enteredUsername = "user123";
        String enteredPassword = "password123";
        editor.putString("username", enteredUsername);
        editor.putString("password", enteredPassword);
        editor.apply();

        if(preferences.getBoolean("Login",false))
        {
            Intent i = new Intent(LoginActivity.this, HomeActivity.class);      //intent is used to jump from login activity to home activity
            startActivity(i);
            finish();
        }
        et_username = findViewById(R.id.et_login_username);
        et_password = findViewById(R.id.et_login_password);
        chk_show_hide = findViewById(R.id.chk_login_show_hide);
        btn_login = findViewById(R.id.btn_login_login);
        tv_new_user = findViewById(R.id.tv_login_new_user);

        chk_show_hide.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener()
        {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked)
            {
                    if(isChecked)
                    {
                        et_password.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    }
                    else
                    {
                        et_password.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
            }
        });
        btn_login.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(et_username.getText().toString().isEmpty())
                {
                  et_username.setError("Please Enter Your Username");
                }
                else if (et_username.getText().toString().length()<8)
                {
                   et_username.setError("Enter Username of atleast 8 characters");
                }
                else if(et_password.getText().toString().isEmpty())
                {
                    et_password.setError("Please Enter Your Password");
                }
                else if (et_password.getText().toString().length()<8)
                {
                    et_password.setError("Enter Password of atleast 8 characters");
                }
                else
                {
                    Toast.makeText(LoginActivity.this,"Login Successfully Done",Toast.LENGTH_SHORT).show();
                    Intent intent =new Intent(LoginActivity.this, HomeActivity.class);
                    editor.putBoolean("Login",true).commit();//while using editor class, commit is must to call
                    editor.putString("username",et_username.getText().toString()).commit();
                    intent.putExtra("username",et_username.getText().toString());
                    intent.putExtra("password",et_password.getText().toString());
                    startActivity(intent);

                }
            }
        });
}}