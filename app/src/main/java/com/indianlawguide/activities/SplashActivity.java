package com.indianlawguide.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;

import androidx.appcompat.app.AppCompatActivity;

import com.indianlawguide.databinding.ActivitySplashBinding;
import com.indianlawguide.utils.DataStoreManager;

public class SplashActivity extends AppCompatActivity {

    private ActivitySplashBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySplashBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Launch target activity immediately without artificial splash delay
        DataStoreManager prefs = DataStoreManager.getInstance(this);
        Intent intent;
        if (prefs.isDisclaimerAccepted()) {
            intent = new Intent(SplashActivity.this, MainActivity.class);
        } else {
            intent = new Intent(SplashActivity.this, DisclaimerActivity.class);
        }
        startActivity(intent);
        finish();
        overridePendingTransition(0, 0);
    }
}
