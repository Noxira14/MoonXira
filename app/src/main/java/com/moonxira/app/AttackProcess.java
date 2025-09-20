package com.moonxira.app;

public class AttackProcess {
    private String method;
    private String target;
    private int duration;
    private int progress;
    private String status;
    private long startTime;
    
    public AttackProcess(String method, String target, int duration, int progress, String status) {
        this.method = method;
        this.target = target;
        this.duration = duration;
        this.progress = progress;
        this.status = status;
        this.startTime = System.currentTimeMillis();
    }
    
    public String getMethod() {
        return method;
    }
    
    public void setMethod(String method) {
        this.method = method;
    }
    
    public String getTarget() {
        return target;
    }
    
    public void setTarget(String target) {
        this.target = target;
    }
    
    public int getDuration() {
        return duration;
    }
    
    public void setDuration(int duration) {
        this.duration = duration;
    }
    
    public int getProgress() {
        return progress;
    }
    
    public void setProgress(int progress) {
        this.progress = progress;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public long getStartTime() {
        return startTime;
    }
    
    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }
    
    public String getElapsedTime() {
        long elapsed = (System.currentTimeMillis() - startTime) / 1000;
        return String.format("%02d:%02d", elapsed / 60, elapsed % 60);
    }
}
