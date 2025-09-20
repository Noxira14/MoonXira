package com.moonxira.app;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.moonxira.app.services.AttackService;

public class AttackActivity extends AppCompatActivity {
    
    private TextView methodTitleText;
    private TextView methodDescriptionText;
    private ImageView methodIcon;
    private EditText targetUrlEdit;
    private EditText durationEdit;
    private EditText threadsEdit;
    private Button startAttackButton;
    private Button stopAttackButton;
    private Button backButton;
    private CardView configCard;
    private CardView statusCard;
    private ProgressBar attackProgress;
    private TextView statusText;
    
    private String methodName;
    private boolean isAttackRunning = false;
    private Handler handler = new Handler(Looper.getMainLooper());
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attack);
        
        initViews();
        setupMethodInfo();
        setupClickListeners();
        startAnimations();
    }
    
    private void initViews() {
        methodTitleText = findViewById(R.id.methodTitleText);
        methodDescriptionText = findViewById(R.id.methodDescriptionText);
        methodIcon = findViewById(R.id.methodIcon);
        targetUrlEdit = findViewById(R.id.targetUrlEdit);
        durationEdit = findViewById(R.id.durationEdit);
        threadsEdit = findViewById(R.id.threadsEdit);
        startAttackButton = findViewById(R.id.startAttackButton);
        stopAttackButton = findViewById(R.id.stopAttackButton);
        backButton = findViewById(R.id.backButton);
        configCard = findViewById(R.id.configCard);
        statusCard = findViewById(R.id.statusCard);
        attackProgress = findViewById(R.id.attackProgress);
        statusText = findViewById(R.id.statusText);
    }
    
    private void setupMethodInfo() {
        Intent intent = getIntent();
        methodName = intent.getStringExtra("method_name");
        String methodTitle = intent.getStringExtra("method_title");
        String methodDescription = intent.getStringExtra("method_description");
        
        methodTitleText.setText(methodTitle);
        methodDescriptionText.setText(methodDescription);
        
        // Set default values
        durationEdit.setText("60");
        threadsEdit.setText("100");
    }
    
    private void setupClickListeners() {
        startAttackButton.setOnClickListener(v -> startAttack());
        stopAttackButton.setOnClickListener(v -> stopAttack());
        backButton.setOnClickListener(v -> finish());
    }
    
    private void startAttack() {
        String targetUrl = targetUrlEdit.getText().toString().trim();
        String duration = durationEdit.getText().toString().trim();
        String threads = threadsEdit.getText().toString().trim();
        
        if (targetUrl.isEmpty()) {
            Toast.makeText(this, "Please enter target URL", Toast.LENGTH_SHORT).show();
            return;
        }
        
        if (duration.isEmpty()) {
            Toast.makeText(this, "Please enter duration", Toast.LENGTH_SHORT).show();
            return;
        }
        
        if (threads.isEmpty()) {
            Toast.makeText(this, "Please enter threads", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Start attack service
        Intent serviceIntent = new Intent(this, AttackService.class);
        serviceIntent.putExtra("method", methodName);
        serviceIntent.putExtra("target", targetUrl);
        serviceIntent.putExtra("duration", Integer.parseInt(duration));
        serviceIntent.putExtra("threads", Integer.parseInt(threads));
        startService(serviceIntent);
        
        isAttackRunning = true;
        updateUI();
        
        // Simulate attack progress
        simulateAttackProgress(Integer.parseInt(duration));
        
        Toast.makeText(this, "Attack started!", Toast.LENGTH_SHORT).show();
    }
    
    private void stopAttack() {
        Intent serviceIntent = new Intent(this, AttackService.class);
        stopService(serviceIntent);
        
        isAttackRunning = false;
        updateUI();
        
        Toast.makeText(this, "Attack stopped!", Toast.LENGTH_SHORT).show();
    }
    
    private void updateUI() {
        if (isAttackRunning) {
            startAttackButton.setVisibility(View.GONE);
            stopAttackButton.setVisibility(View.VISIBLE);
            attackProgress.setVisibility(View.VISIBLE);
            statusText.setText("Attack in progress...");
            statusText.setTextColor(getResources().getColor(android.R.color.holo_orange_light));
        } else {
            startAttackButton.setVisibility(View.VISIBLE);
            stopAttackButton.setVisibility(View.GONE);
            attackProgress.setVisibility(View.GONE);
            statusText.setText("Ready to attack");
            statusText.setTextColor(getResources().getColor(android.R.color.holo_green_light));
        }
    }
    
    private void simulateAttackProgress(int duration) {
        attackProgress.setMax(duration);
        attackProgress.setProgress(0);
        
        Runnable progressRunnable = new Runnable() {
            int progress = 0;
            
            @Override
            public void run() {
                if (isAttackRunning && progress < duration) {
                    progress++;
                    attackProgress.setProgress(progress);
                    statusText.setText("Attack in progress... " + progress + "/" + duration + "s");
                    handler.postDelayed(this, 1000);
                } else if (progress >= duration) {
                    isAttackRunning = false;
                    updateUI();
                    statusText.setText("Attack completed!");
                    statusText.setTextColor(getResources().getColor(android.R.color.holo_blue_light));
                }
            }
        };
        
        handler.post(progressRunnable);
    }
    
    private void startAnimations() {
        // Animate cards
        configCard.setAlpha(0f);
        configCard.setTranslationY(100f);
        ObjectAnimator.ofFloat(configCard, "alpha", 0f, 1f).setDuration(800).start();
        ObjectAnimator.ofFloat(configCard, "translationY", 100f, 0f).setDuration(800).start();
        
        statusCard.setAlpha(0f);
        statusCard.setTranslationY(100f);
        ObjectAnimator.ofFloat(statusCard, "alpha", 0f, 1f).setDuration(800).setStartDelay(200).start();
        ObjectAnimator.ofFloat(statusCard, "translationY", 100f, 0f).setDuration(800).setStartDelay(200).start();
        
        // Animate method icon rotation
        ObjectAnimator iconRotation = ObjectAnimator.ofFloat(methodIcon, "rotation", 0f, 360f);
        iconRotation.setDuration(2000);
        iconRotation.setRepeatCount(ObjectAnimator.INFINITE);
        iconRotation.start();
    }
}
