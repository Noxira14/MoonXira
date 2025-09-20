package com.moonxira.app;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MonitorActivity extends AppCompatActivity {
    
    private RecyclerView attacksRecyclerView;
    private AttackMonitorAdapter adapter;
    private List<AttackProcess> runningAttacks;
    private Button backButton;
    private TextView titleText;
    private CardView statsCard;
    private TextView totalAttacksText;
    private TextView activeAttacksText;
    private TextView totalTrafficText;
    
    private Handler handler = new Handler(Looper.getMainLooper());
    private Random random = new Random();
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_monitor);
        
        initViews();
        setupRecyclerView();
        setupClickListeners();
        startAnimations();
        startMonitoring();
    }
    
    private void initViews() {
        attacksRecyclerView = findViewById(R.id.attacksRecyclerView);
        backButton = findViewById(R.id.backButton);
        titleText = findViewById(R.id.titleText);
        statsCard = findViewById(R.id.statsCard);
        totalAttacksText = findViewById(R.id.totalAttacksText);
        activeAttacksText = findViewById(R.id.activeAttacksText);
        totalTrafficText = findViewById(R.id.totalTrafficText);
    }
    
    private void setupRecyclerView() {
        runningAttacks = new ArrayList<>();
        // Add some demo attacks
        runningAttacks.add(new AttackProcess("MoonXHttp", "example.com", 120, 50, "Running"));
        runningAttacks.add(new AttackProcess("MoonXFast", "test.org", 90, 75, "Running"));
        runningAttacks.add(new AttackProcess("MoonXSyn", "demo.net", 180, 30, "Running"));
        
        adapter = new AttackMonitorAdapter(runningAttacks);
        attacksRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        attacksRecyclerView.setAdapter(adapter);
    }
    
    private void setupClickListeners() {
        backButton.setOnClickListener(v -> finish());
    }
    
    private void startAnimations() {
        // Animate title
        ObjectAnimator titleAnimator = ObjectAnimator.ofFloat(titleText, "alpha", 0f, 1f);
        titleAnimator.setDuration(1000);
        titleAnimator.start();
        
        // Animate stats card
        statsCard.setAlpha(0f);
        statsCard.setTranslationY(-100f);
        ObjectAnimator.ofFloat(statsCard, "alpha", 0f, 1f).setDuration(800).start();
        ObjectAnimator.ofFloat(statsCard, "translationY", -100f, 0f).setDuration(800).start();
        
        // Animate recycler view items
        for (int i = 0; i < attacksRecyclerView.getChildCount(); i++) {
            attacksRecyclerView.getChildAt(i).setAlpha(0f);
            attacksRecyclerView.getChildAt(i).setTranslationX(200f);
            ObjectAnimator.ofFloat(attacksRecyclerView.getChildAt(i), "alpha", 0f, 1f)
                .setDuration(600)
                .setStartDelay(i * 100)
                .start();
            ObjectAnimator.ofFloat(attacksRecyclerView.getChildAt(i), "translationX", 200f, 0f)
                .setDuration(600)
                .setStartDelay(i * 100)
                .start();
        }
    }
    
    private void startMonitoring() {
        Runnable monitoringRunnable = new Runnable() {
            @Override
            public void run() {
                updateStats();
                updateAttackProgress();
                handler.postDelayed(this, 2000); // Update every 2 seconds
            }
        };
        handler.post(monitoringRunnable);
    }
    
    private void updateStats() {
        int totalAttacks = runningAttacks.size();
        int activeAttacks = 0;
        for (AttackProcess attack : runningAttacks) {
            if ("Running".equals(attack.getStatus())) {
                activeAttacks++;
            }
        }
        
        // Generate random traffic data
        double totalTraffic = random.nextDouble() * 1000 + 500; // 500-1500 MB/s
        
        totalAttacksText.setText(String.valueOf(totalAttacks));
        activeAttacksText.setText(String.valueOf(activeAttacks));
        totalTrafficText.setText(String.format("%.1f MB/s", totalTraffic));
    }
    
    private void updateAttackProgress() {
        for (AttackProcess attack : runningAttacks) {
            if ("Running".equals(attack.getStatus())) {
                int newProgress = Math.min(attack.getProgress() + random.nextInt(5) + 1, 100);
                attack.setProgress(newProgress);
                
                if (newProgress >= 100) {
                    attack.setStatus("Completed");
                }
            }
        }
        adapter.notifyDataSetChanged();
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}
