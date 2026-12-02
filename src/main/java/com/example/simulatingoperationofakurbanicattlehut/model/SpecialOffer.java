package com.example.simulatingoperationofakurbanicattlehut.model;

public class SpecialOffer {
    private String offerType, conditions, validityPeriod, mediaAssetName, mediaCategory, tags;

    public SpecialOffer(int id, MarketingOfficer value, String text, String text1, String image, String promo, String eid, int viewsCount, int clicksCount) {
    }


    public String getOfferType() {
        return offerType;
    }

    public String getConditions() {
        return conditions;
    }

    public String getValidityPeriod() {
        return validityPeriod;
    }

    public void setOfferType(String offerType) {
        this.offerType = offerType;
    }

    public void setConditions(String conditions) {
        this.conditions = conditions;
    }

    @Override
    public String toString() {
        return "SpecialOffer{" +
                "offerType='" + offerType + '\'' +
                ", conditions='" + conditions + '\'' +
                ", validityPeriod='" + validityPeriod + '\'' +
                ", mediaAssetName='" + mediaAssetName + '\'' +
                ", mediaCategory='" + mediaCategory + '\'' +
                ", tags='" + tags + '\'' +
                ", offerId=" + offerId +
                ", viewsCount=" + viewsCount +
                ", clicksCount=" + clicksCount +
                '}';
    }

    public void setValidityPeriod(String validityPeriod) {
        this.validityPeriod = validityPeriod;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public void setMediaCategory(String mediaCategory) {
        this.mediaCategory = mediaCategory;
    }

    public void setMediaAssetName(String mediaAssetName) {
        this.mediaAssetName = mediaAssetName;
    }

    public void setViewsCount(int viewsCount) {
        this.viewsCount = viewsCount;
    }

    public void setClicksCount(int clicksCount) {
        this.clicksCount = clicksCount;
    }

    public String getMediaAssetName() {
        return mediaAssetName;
    }

    public String getMediaCategory() {
        return mediaCategory;
    }

    public String getTags() {
        return tags;
    }

    public int getOfferId() {
        return offerId;
    }

    public int getViewsCount() {
        return viewsCount;
    }

    public int getClicksCount() {
        return clicksCount;
    }

    public SpecialOffer(String offerType, String conditions, String validityPeriod, String mediaAssetName, String mediaCategory, String tags, int offerId, int viewsCount, int clicksCount) {
        this.offerType = offerType;
        this.conditions = conditions;
        this.validityPeriod = validityPeriod;
        this.mediaAssetName = mediaAssetName;
        this.mediaCategory = mediaCategory;
        this.tags = tags;
        this.offerId = offerId;
        this.viewsCount = viewsCount;
        this.clicksCount = clicksCount;
    }

    private int offerId, viewsCount, clicksCount;

    public double getEngagementRate() {
        return viewsCount == 0 ? 0.0 : ((double) clicksCount / viewsCount) * 100.0;
    }
}
