package com.example.simulatingoperationofakurbanicattlehut.model;

public class PublicNotice {
    private String  category, title, message, status;
    private int noticeId,highlightPosition;


    private boolean isFeatured;


    public void setCategory(String category) {
        this.category = category;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "PublicNotice{" +
                "category='" + category + '\'' +
                ", title='" + title + '\'' +
                ", message='" + message + '\'' +
                ", status='" + status + '\'' +
                ", noticeId=" + noticeId +
                ", highlightPosition=" + highlightPosition +
                ", isFeatured=" + isFeatured +
                '}';
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setHighlightPosition(int highlightPosition) {
        this.highlightPosition = highlightPosition;
    }

    public String getCategory() {
        return category;
    }

    public String getTitle() {
        return title;
    }

    public String getMessage() {
        return message;
    }

    public String getStatus() {
        return status;
    }

    public int getNoticeId() {
        return noticeId;
    }

    public int getHighlightPosition() {
        return highlightPosition;
    }

    public boolean isFeatured() {
        return isFeatured;
    }

    public PublicNotice(String category, String title, String message, String status, int noticeId, int highlightPosition, boolean isFeatured) {
        this.category = category;
        this.title = title;
        this.message = message;
        this.status = status;
        this.noticeId = noticeId;
        this.highlightPosition = highlightPosition;
        this.isFeatured = isFeatured;
    }
}
