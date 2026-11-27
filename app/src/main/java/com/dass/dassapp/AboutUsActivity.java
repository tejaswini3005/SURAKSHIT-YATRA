package com.dass.dassapp;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
public class AboutUsActivity extends AppCompatActivity
{
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_us);

        //find feedback button by its ID
        Button feedbackButton = findViewById(R.id.feedbackButton);
        //Set an OnClickListener to handle button click
        feedbackButton.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                // Launch a FeedbackActivity or a dialog to collect feedback
                Intent feedbackIntent = new Intent(AboutUsActivity.this, FeedbackActivity.class);
                startActivity(feedbackIntent);
            }
        });

        //Find the email button by its ID
        Button emailButton = findViewById(R.id.emailButton);
        // Set an OnClickListener to handle button click
        emailButton.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                String email = "SurakshitYatra05@gmail.com"; // Replace with your email address
                Intent emailIntent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
                startActivity(emailIntent);
            }
        });

        // Find the Instagram button by its ID
        Button instagramButton = findViewById(R.id.instagramButton);
        // Set an OnClickListener to handle button click
        instagramButton.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                String instagramUsername = "_tejaswini__05";
                Uri uri = Uri.parse("http://instagram.com/_u/" + instagramUsername);
                //try to opening the Instagram app
                Intent instaIntent = new Intent(Intent.ACTION_VIEW, uri);
                instaIntent.setPackage("com.instagram.android");

                try {
                    startActivity(instaIntent);
                    }
                catch (ActivityNotFoundException e)
                {
                    // if instagram app is not there in your phone then open on web page
                    Uri webUri = Uri.parse("http://instagram.com/" + instagramUsername);
                    Intent webIntent = new Intent(Intent.ACTION_VIEW, webUri);
                    startActivity(webIntent);
                }
            }
        });
    }
}
