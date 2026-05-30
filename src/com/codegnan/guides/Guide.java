package com.codegnan.guides;

public class Guide {
    protected int guideId;
    protected String guideName;
    protected String language;
    protected int experience;

    public Guide(int guideId, String guideName, String language, int experience) {
        this.guideId = guideId;
        this.guideName = guideName;
        this.language = language;
        this.experience = experience;
    }

    public int getGuideId() {
        return guideId;
    }

    public void setGuideId(int guideId) {
        this.guideId = guideId;
    }

    public String getGuideName() {
        return guideName;
    }

    public void setGuideName(String guideName) {
        this.guideName = guideName;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }
}
