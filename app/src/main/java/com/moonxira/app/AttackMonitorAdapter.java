package com.moonxira.app;

import android.animation.ObjectAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AttackMonitorAdapter extends RecyclerView.Adapter<AttackMonitorAdapter.AttackViewHolder> {
    
    private List<AttackProcess> attacks;
    
    public AttackMonitorAdapter(List<AttackProcess> attacks) {
        this.attacks = attacks;
    }
    
    @NonNull
    @Override
    public AttackViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_attack_monitor, parent, false);
        return new AttackViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull AttackViewHolder holder, int position) {
        AttackProcess attack = attacks.get(position);
        holder.bind(attack);
        
        // Add pulse animation for running attacks
        if ("Running".equals(attack.getStatus())) {
            ObjectAnimator pulseAnimator = ObjectAnimator.ofFloat(holder.statusIndicator, "alpha", 0.3f, 1f);
            pulseAnimator.setDuration(1000);
            pulseAnimator.setRepeatCount(ObjectAnimator.INFINITE);
            pulseAnimator.setRepeatMode(ObjectAnimator.REVERSE);
            pulseAnimator.start();
        }
    }
    
    @Override
    public int getItemCount() {
        return attacks.size();
    }
    
    class AttackViewHolder extends RecyclerView.ViewHolder {
        private CardView cardView;
        private TextView methodText;
        private TextView targetText;
        private TextView statusText;
        private TextView elapsedTimeText;
        private ProgressBar progressBar;
        private TextView progressText;
        private View statusIndicator;
        
        public AttackViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.attackCard);
            methodText = itemView.findViewById(R.id.methodText);
            targetText = itemView.findViewById(R.id.targetText);
            statusText = itemView.findViewById(R.id.statusText);
            elapsedTimeText = itemView.findViewById(R.id.elapsedTimeText);
            progressBar = itemView.findViewById(R.id.progressBar);
            progressText = itemView.findViewById(R.id.progressText);
            statusIndicator = itemView.findViewById(R.id.statusIndicator);
        }
        
        public void bind(AttackProcess attack) {
            methodText.setText(attack.getMethod());
            targetText.setText(attack.getTarget());
            statusText.setText(attack.getStatus());
            elapsedTimeText.setText(attack.getElapsedTime());
            progressBar.setProgress(attack.getProgress());
            progressText.setText(attack.getProgress() + "%");
            
            // Set status indicator color
            int color;
            switch (attack.getStatus()) {
                case "Running":
                    color = itemView.getContext().getResources().getColor(android.R.color.holo_green_light);
                    break;
                case "Completed":
                    color = itemView.getContext().getResources().getColor(android.R.color.holo_blue_light);
                    break;
                case "Failed":
                    color = itemView.getContext().getResources().getColor(android.R.color.holo_red_light);
                    break;
                default:
                    color = itemView.getContext().getResources().getColor(android.R.color.darker_gray);
                    break;
            }
            statusIndicator.setBackgroundColor(color);
            statusText.setTextColor(color);
        }
    }
}
