package com.example.stopframeanimation;

import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.view.animation.Animation;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });

        ImageView img1 = findViewById(R.id.img1);
        img1.setBackgroundResource(R.drawable.animation);

        AnimationDrawable animation = (AnimationDrawable) img1.getBackground();
        animation.start();

        ImageView img2 = findViewById(R.id.img2);
        img2.setBackgroundResource(R.drawable.my_animation);

        AnimationDrawable my_animation = (AnimationDrawable) img2.getBackground();
        my_animation.start();
    }
}