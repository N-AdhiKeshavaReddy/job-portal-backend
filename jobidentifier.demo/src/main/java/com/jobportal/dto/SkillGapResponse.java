package com.jobportal.dto;

import java.util.Set;

public class SkillGapResponse {

    private int matchPercentage;
    private Set<String> matchedSkills;
    private Set<String> missingSkills;

    public SkillGapResponse(
            int matchPercentage,
            Set<String> matchedSkills,
            Set<String> missingSkills
    ) {
        this.matchPercentage = matchPercentage;
        this.matchedSkills = matchedSkills;
        this.missingSkills = missingSkills;
    }

    public int getMatchPercentage() {
        return matchPercentage;
    }

    public Set<String> getMatchedSkills() {
        return matchedSkills;
    }

    public Set<String> getMissingSkills() {
        return missingSkills;
    }
}
