package com.example.simulatingoperationofakurbanicattlehut.model;

public class MarketingOfficer {
    private String  name, email, accessLevel;
    private int officerId;

    public MarketingOfficer(String name, String email, String accessLevel, int officerId) {
        this.name = name;
        this.email = email;
        this.accessLevel = accessLevel;
        this.officerId = officerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getAccessLevel() {
        return accessLevel;
    }

    public int getOfficerId() {
        return officerId;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAccessLevel(String accessLevel) {
        this.accessLevel = accessLevel;
    }

    @Override
    public String toString() {
        return null;
    }

    public int getText() {
    }

    public void setHighlightPosition(int pos) {
    }

    public void setFeatured(boolean selected) {
    }

    public void setMediaAssetName(String text) {
    }

    public void setTags(String text) {
    }

    public void setMediaCategory(MarketingOfficer value) {
    }

    public boolean getOfferId() {
    }
}
