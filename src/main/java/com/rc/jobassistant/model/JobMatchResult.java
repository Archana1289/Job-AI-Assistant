
package com.rc.jobassistant.model;

import java.util.List;

public class JobMatchResult {

    private String title;
    private String company;
    private double matchPercentage;
    private List<String> matchedSkills;
    private List<String> missingSkills;

    public JobMatchResult() {
    }

    public JobMatchResult(String title, String company,
                          double matchPercentage,
                          List<String> matchedSkills,
                          List<String> missingSkills) {

        this.title = title;
        this.company = company;
        this.matchPercentage = matchPercentage;
        this.matchedSkills = matchedSkills;
        this.missingSkills = missingSkills;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public double getMatchPercentage() {
        return matchPercentage;
    }

    public void setMatchPercentage(double matchPercentage) {
        this.matchPercentage = matchPercentage;
    }

    public List<String> getMatchedSkills() {
        return matchedSkills;
    }

    public void setMatchedSkills(List<String> matchedSkills) {
        this.matchedSkills = matchedSkills;
    }

    public List<String> getMissingSkills() {
        return missingSkills;
    }

    public void setMissingSkills(List<String> missingSkills) {
        this.missingSkills = missingSkills;
    }
}
