package com.VinaSandri.prayid;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ImageView logo = findViewById(R.id.logo);
        View greenSpread = findViewById(R.id.green_spread);

        // 1️⃣ Logo fade in
        logo.setScaleX(0.9f);
        logo.setScaleY(0.9f);

        logo.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(1200)
                .setStartDelay(300)
                .start();


        // 2️⃣ Green spread animation (dari logo)
        new Handler(Looper.getMainLooper()).postDelayed(() -> {

            float scale = 15f; // cukup untuk nutup 1 layar

            ObjectAnimator scaleX = ObjectAnimator.ofFloat(greenSpread, "scaleX", 0f, scale);
            ObjectAnimator scaleY = ObjectAnimator.ofFloat(greenSpread, "scaleY", 0f, scale);

            AnimatorSet spreadAnim = new AnimatorSet();
            spreadAnim.playTogether(scaleX, scaleY);
            spreadAnim.setDuration(1000);
            spreadAnim.start();

        }, 1700);

        // 3️⃣ Pindah ke Login
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, LoginActivity.class));
            overridePendingTransition(0, 0);
            finish();
        }, 2700);
    }
}
