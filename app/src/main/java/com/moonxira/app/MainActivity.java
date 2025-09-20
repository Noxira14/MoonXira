package com.moonxira.app;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    
    private RecyclerView methodsRecyclerView;
    private MethodsAdapter methodsAdapter;
    private List<AttackMethod> attackMethods;
    private TextView titleText;
    private ImageView logoImage;
    private CardView statusCard;
    private Button monitorButton;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        initViews();
        setupAttackMethods();
        setupRecyclerView();
        startAnimations();
    }
    
    private void initViews() {
        methodsRecyclerView = findViewById(R.id.methodsRecyclerView);
        titleText = findViewById(R.id.titleText);
        logoImage = findViewById(R.id.logoImage);
        statusCard = findViewById(R.id.statusCard);
        monitorButton = findViewById(R.id.monitorButton);
        
        monitorButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MonitorActivity.class);
            startActivity(intent);
        });
    }
    
    private void setupAttackMethods() {
        attackMethods = new ArrayList<>();
        attackMethods.add(new AttackMethod("MoonXHttp", "HTTP Flood Attack", "High-speed HTTP requests", R.drawable.ic_http));
        attackMethods.add(new AttackMethod("MoonXFast", "Fast Attack", "Rapid connection flood", R.drawable.ic_fast));
        attackMethods.add(new AttackMethod("MoonXSlow", "Slow Attack", "Slowloris-style attack", R.drawable.ic_slow));
        attackMethods.add(new AttackMethod("MoonXGbps", "Gbps Attack", "High bandwidth flood", R.drawable.ic_gbps));
        attackMethods.add(new AttackMethod("MoonXSyn", "SYN Flood", "TCP SYN flood attack", R.drawable.ic_syn));
        attackMethods.add(new AttackMethod("MoonXRst", "RST Attack", "TCP RST packet flood", R.drawable.ic_rst));
        attackMethods.add(new AttackMethod("MoonXPps", "PPS Attack", "Packets per second flood", R.drawable.ic_pps));
        attackMethods.add(new AttackMethod("MoonXGood", "Good Attack", "Optimized flood method", R.drawable.ic_good));
        attackMethods.add(new AttackMethod("MoonXHigh", "High Attack", "High-intensity flood", R.drawable.ic_high));
        attackMethods.add(new AttackMethod("MoonXStars", "Stars Attack", "Multi-vector attack", R.drawable.ic_stars));
        attackMethods.add(new AttackMethod("MoonXSus", "Sus Attack", "Stealth attack method", R.drawable.ic_sus));
        attackMethods.add(new AttackMethod("MoonXkill", "Kill Attack", "Termination flood", R.drawable.ic_kill));
    }
    
    private void setupRecyclerView() {
        methodsAdapter = new MethodsAdapter(attackMethods, this::onMethodSelected);
        methodsRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        methodsRecyclerView.setAdapter(methodsAdapter);
    }
    
    private void onMethodSelected(AttackMethod method) {
        Intent intent = new Intent(MainActivity.this, AttackActivity.class);
        intent.putExtra("method_name", method.getName());
        intent.putExtra("method_title", method.getTitle());
        intent.putExtra("method_description", method.getDescription());
        startActivity(intent);
    }
    
    private void startAnimations() {
        // Animate title
        ObjectAnimator titleAnimator = ObjectAnimator.ofFloat(titleText, "alpha", 0f, 1f);
        titleAnimator.setDuration(1500);
        titleAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        titleAnimator.start();
        
        // Animate logo rotation
        ObjectAnimator logoAnimator = ObjectAnimator.ofFloat(logoImage, "rotation", 0f, 360f);
        logoAnimator.setDuration(2000);
        logoAnimator.setRepeatCount(ObjectAnimator.INFINITE);
        logoAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        logoAnimator.start();
        
        // Animate cards with delay
        for (int i = 0; i < methodsRecyclerView.getChildCount(); i++) {
            View child = methodsRecyclerView.getChildAt(i);
            if (child != null) {
                child.setAlpha(0f);
                child.setTranslationY(100f);
                ObjectAnimator.ofFloat(child, "alpha", 0f, 1f)
                    .setDuration(800)
                    .setStartDelay(i * 100)
                    .start();
                ObjectAnimator.ofFloat(child, "translationY", 100f, 0f)
                    .setDuration(800)
                    .setStartDelay(i * 100)
                    .start();
            }
        }
    }
}
