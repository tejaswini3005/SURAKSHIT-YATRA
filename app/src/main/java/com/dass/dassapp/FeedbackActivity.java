package com.dass.dassapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
public class FeedbackActivity extends AppCompatActivity
{
    private EditText feedbackEditText;
    private Button submitButton;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback);
        feedbackEditText = findViewById(R.id.feedbackEditText);
        submitButton = findViewById(R.id.submitButton);

        submitButton.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                // Get the feedback text entered by the user
                String userFeedback = feedbackEditText.getText().toString();
                Toast.makeText(FeedbackActivity.this, "Feedback submitted: " + userFeedback, Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
