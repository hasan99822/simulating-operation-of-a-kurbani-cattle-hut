package com.example.simulatingoperationofakurbanicattlehut.model;

import java.time.LocalDate;

public class SeasonalPromotion {
    private String title, objective, promotionalPeriod, plannedActivities, status;

    public String getTitle() {
        return title;
    }

    public String getObjective() {
        return objective;
    }

    @Override
    public String toString() {
        return "SeasonalPromotion{" +
                "title='" + title + '\'' +
                ", objective='" + objective + '\'' +
                ", promotionalPeriod='" + promotionalPeriod + '\'' +
                ", plannedActivities='" + plannedActivities + '\'' +
                ", status='" + status + '\'' +
                ", promotionId=" + promotionId +
                ", releaseTime=" + releaseTime +
                ", releaseDate=" + releaseDate +
                '}';
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setObjective(String objective) {
        this.objective = objective;
    }

    public void setPromotionalPeriod(String promotionalPeriod) {
        this.promotionalPeriod = promotionalPeriod;
    }

    public void setPlannedActivities(String plannedActivities) {
        this.plannedActivities = plannedActivities;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setReleaseTime(int releaseTime) {
        this.releaseTime = releaseTime;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getPromotionalPeriod() {
        return promotionalPeriod;
    }

    public String getPlannedActivities() {
        return plannedActivities;
    }

    public String getStatus() {
        return status;
    }

    public int getPromotionId() {
        return promotionId;
    }

    public int getReleaseTime() {
        return releaseTime;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public SeasonalPromotion(String title, String objective, String promotionalPeriod, String plannedActivities, String status, int promotionId, int releaseTime, LocalDate releaseDate) {
        this.title = title;
        this.objective = objective;
        this.promotionalPeriod = promotionalPeriod;
        this.plannedActivities = plannedActivities;
        this.status = status;
        this.promotionId = promotionId;
        this.releaseTime = releaseTime;
        this.releaseDate = releaseDate;
    }

    private int promotionId,releaseTime;


    private LocalDate releaseDate;

}
