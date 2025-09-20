package com.moonxira.app;

public class AttackMethod {
    private String name;
    private String title;
    private String description;
    private int iconResource;
    
    public AttackMethod(String name, String title, String description, int iconResource) {
        this.name = name;
        this.title = title;
        this.description = description;
        this.iconResource = iconResource;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public int getIconResource() {
        return iconResource;
    }
    
    public void setIconResource(int iconResource) {
        this.iconResource = iconResource;
    }
}
