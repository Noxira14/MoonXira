package com.moonxira.app;

import android.animation.ObjectAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MethodsAdapter extends RecyclerView.Adapter<MethodsAdapter.MethodViewHolder> {
    
    private List<AttackMethod> methods;
    private OnMethodClickListener listener;
    
    public interface OnMethodClickListener {
        void onMethodClick(AttackMethod method);
    }
    
    public MethodsAdapter(List<AttackMethod> methods, OnMethodClickListener listener) {
        this.methods = methods;
        this.listener = listener;
    }
    
    @NonNull
    @Override
    public MethodViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_attack_method, parent, false);
        return new MethodViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull MethodViewHolder holder, int position) {
        AttackMethod method = methods.get(position);
        holder.bind(method);
        
        // Add entrance animation
        holder.itemView.setAlpha(0f);
        holder.itemView.setTranslationY(100f);
        ObjectAnimator.ofFloat(holder.itemView, "alpha", 0f, 1f)
                .setDuration(600)
                .setStartDelay(position * 50)
                .start();
        ObjectAnimator.ofFloat(holder.itemView, "translationY", 100f, 0f)
                .setDuration(600)
                .setStartDelay(position * 50)
                .start();
    }
    
    @Override
    public int getItemCount() {
        return methods.size();
    }
    
    class MethodViewHolder extends RecyclerView.ViewHolder {
        private CardView cardView;
        private ImageView iconImageView;
        private TextView titleTextView;
        private TextView descriptionTextView;
        
        public MethodViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.methodCard);
            iconImageView = itemView.findViewById(R.id.methodIcon);
            titleTextView = itemView.findViewById(R.id.methodTitle);
            descriptionTextView = itemView.findViewById(R.id.methodDescription);
            
            cardView.setOnClickListener(v -> {
                if (listener != null) {
                    // Add click animation
                    ObjectAnimator scaleX = ObjectAnimator.ofFloat(cardView, "scaleX", 1f, 0.95f, 1f);
                    ObjectAnimator scaleY = ObjectAnimator.ofFloat(cardView, "scaleY", 1f, 0.95f, 1f);
                    scaleX.setDuration(200);
                    scaleY.setDuration(200);
                    scaleX.start();
                    scaleY.start();
                    
                    listener.onMethodClick(methods.get(getAdapterPosition()));
                }
            });
        }
        
        public void bind(AttackMethod method) {
            titleTextView.setText(method.getTitle());
            descriptionTextView.setText(method.getDescription());
            iconImageView.setImageResource(method.getIconResource());
        }
    }
}
