package com.dass.dassapp;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.content.Intent;
public class SplashActivity extends AppCompatActivity
{
    TextView tv_welcome, tv_title, tv_subtitle;
    ImageView carImageView;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        preferences = PreferenceManager.getDefaultSharedPreferences(SplashActivity.this);
        tv_welcome = findViewById(R.id.tv_welcome);
        tv_title = findViewById(R.id.tv_main_title);
        tv_subtitle = findViewById(R.id.tv_main_subtitle);
        carImageView = findViewById(R.id.iv_car);

        // Animation for "Welcome" TextView (smooth movement one time)
        ObjectAnimator welcomeTranslateXAnimator = ObjectAnimator.ofFloat(tv_welcome, "translationX", -500f, 0f);
        welcomeTranslateXAnimator.setDuration(2500);
        // Animation for car (smooth movement one time)
        ObjectAnimator carAnimatorX = ObjectAnimator.ofFloat(carImageView, "translationX", -500f, 2000f);
        carAnimatorX.setDuration(10000); // Adjust duration for a faster movement
        carAnimatorX.setInterpolator(new DecelerateInterpolator());
        // Create an AnimatorSet and add both animations to it
        AnimatorSet animationSet = new AnimatorSet();
        animationSet.playTogether(welcomeTranslateXAnimator, carAnimatorX);
        // Set an animation listener to start the next activity when the car animation ends
        animationSet.addListener(new Animator.AnimatorListener()
        {
            @Override
            public void onAnimationStart(Animator animation)
            {
                // Animation start event (not needed)
            }
            @Override
            public void onAnimationEnd(Animator animation)
            {
                // Transition to the next activity
                Intent i = new Intent(SplashActivity.this, LoginActivity.class);
                startActivity(i);
                finish();
            }
            @Override
            public void onAnimationCancel(Animator animation)
            {
                // Animation cancel event (not needed)
            }
            @Override
            public void onAnimationRepeat(Animator animation)
            {
                // Animation repeat event (not needed)
            }
        });
        animationSet.start();

        // Text animations (similar to your previous code)
        ObjectAnimator textTranslateXAnimator1 = ObjectAnimator.ofFloat(tv_title, "translationX", -500f, 0f);
        textTranslateXAnimator1.setDuration(2500);
        ObjectAnimator textTranslateXAnimator2 = ObjectAnimator.ofFloat(tv_subtitle, "translationX", 500f, 0f);
        textTranslateXAnimator2.setDuration(2500);
        // Create an AnimatorSet for text animations and add the textTranslateXAnimator1 and textTranslateXAnimator2 to it
        AnimatorSet textAnimation = new AnimatorSet();
        textAnimation.playTogether(textTranslateXAnimator1, textTranslateXAnimator2);
        textAnimation.start();
    }
}
