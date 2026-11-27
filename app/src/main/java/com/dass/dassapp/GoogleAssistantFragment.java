package com.dass.dassapp;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import androidx.fragment.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import android.telephony.SmsManager;
import android.telephony.TelephonyManager;
import java.util.ArrayList;

public class GoogleAssistantFragment extends Fragment
{
    private static final int SPEECH_REQUEST_CODE = 123;
    private static final int CALL_PERMISSION_REQUEST_CODE = 456;
    private static final int SMS_PERMISSION_REQUEST_CODE = 789;
    private Button callButton;
    private Button sendSmsButton;
    private TextView resultTextView;
    private TelephonyManager telephonyManager;
    private SmsManager smsManager;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {
        View view = inflater.inflate(R.layout.fragment_google_assistant, container, false);
        callButton = view.findViewById(R.id.callButton);
        sendSmsButton = view.findViewById(R.id.sendSmsButton);
        //resultTextView = view.findViewById(R.id.resultTextView);
        telephonyManager = (TelephonyManager) getContext().getSystemService(Context.TELEPHONY_SERVICE);
        smsManager = SmsManager.getDefault();

        callButton.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if (ContextCompat.checkSelfPermission(getContext(), Manifest.permission.CALL_PHONE)
                        != PackageManager.PERMISSION_GRANTED)
                {
                    ActivityCompat.requestPermissions(getActivity(),
                            new String[]{Manifest.permission.CALL_PHONE},
                            CALL_PERMISSION_REQUEST_CODE);
                }
                else
                {
                    // Logic to make a call to a specific number
                    makeCall("7263059436");
                    //makeCall("9049371203");
                }
            }
        });

        sendSmsButton.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if (ContextCompat.checkSelfPermission(getContext(), Manifest.permission.SEND_SMS)
                        != PackageManager.PERMISSION_GRANTED)
                {
                    ActivityCompat.requestPermissions(getActivity(),
                            new String[]{Manifest.permission.SEND_SMS},
                            SMS_PERMISSION_REQUEST_CODE);
                }
                else
                {
                    startVoiceRecognition();
                }
            }
        });
        return view;
    }
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults)
    {
        if (requestCode == CALL_PERMISSION_REQUEST_CODE)
        {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED)
            {
                makeCall("7263059436");
                //makeCall("9049671203");
            }
            else
            {
                Toast.makeText(getContext(), "Call permission denied", Toast.LENGTH_SHORT).show();
            }
        }
        else if (requestCode == SMS_PERMISSION_REQUEST_CODE)
        {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED)
            {
                startVoiceRecognition();
            }
            else
            {
                Toast.makeText(getContext(), "SMS permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void makeCall(String phoneNumber)
    {
        // Check if the device has the capability to make phone calls
        if (telephonyManager.getPhoneType() == TelephonyManager.PHONE_TYPE_NONE)
        {
            Toast.makeText(getContext(), "This device does not support phone calls.", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent callIntent = new Intent(Intent.ACTION_CALL);
        callIntent.setData(android.net.Uri.parse("tel:" + phoneNumber));
        try
        {
            startActivity(callIntent);
        }
        catch (SecurityException e)
        {
            e.printStackTrace();
            Toast.makeText(getContext(), "Call permission denied", Toast.LENGTH_SHORT).show();
        }
    }
    private void startVoiceRecognition()
    {
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "Say your message");
        startActivityForResult(intent, SPEECH_REQUEST_CODE);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == SPEECH_REQUEST_CODE && resultCode == Activity.RESULT_OK)
        {
            ArrayList<String> matches = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
            if (matches != null && !matches.isEmpty())
            {
                String spokenText = matches.get(0);
                if (ContextCompat.checkSelfPermission(getContext(), Manifest.permission.SEND_SMS)
                        != PackageManager.PERMISSION_GRANTED)
                {
                    ActivityCompat.requestPermissions(getActivity(),
                            new String[]{Manifest.permission.SEND_SMS},
                            SMS_PERMISSION_REQUEST_CODE);
                }
                else
                {
                    sendSms(spokenText);
                }
            }
        }
    }
    private void sendSms(String message)
    {
        String phoneNumber = "7263059436";
        smsManager.sendTextMessage(phoneNumber, null, message, null, null);
        Toast.makeText(getContext(), "Sending SMS: " + message, Toast.LENGTH_SHORT).show();
    }
}
