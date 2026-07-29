package com.aijobportal.entity;

public class ResumeAnalysis {

    private int resumeScore;
    private int atsScore;
    private int skillGap;
    private String suggestion;

    public int getResumeScore() {
        return resumeScore;
    }

    public void setResumeScore(int resumeScore) {
        this.resumeScore = resumeScore;
    }

    public int getAtsScore() {
        return atsScore;
    }

    public void setAtsScore(int atsScore) {
        this.atsScore = atsScore;
    }

    public int getSkillGap() {
        return skillGap;
    }

    public void setSkillGap(int skillGap) {
        this.skillGap = skillGap;
    }

    public String getSuggestion() {
        return suggestion;
    }

    public void setSuggestion(String suggestion) {
        this.suggestion = suggestion;
    }
}