
package com.rc.jobassistant.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.rc.jobassistant.model.JobMatchResult;
import com.rc.jobassistant.model.job;

@Service
public class JobMatchingService {

    public JobMatchResult calculateMatch(String userSkills, job j) {

        String[] userSkillList = userSkills.toLowerCase().split(",");
        String[] jobSkillList = j.getRequiredSkills().toLowerCase().split(",");

        List<String> matchedSkills = new ArrayList<>();
        List<String> missingSkills = new ArrayList<>();

        for (String jobSkill : jobSkillList) {

            boolean found = false;

            for (String userSkill : userSkillList) {

                if (jobSkill.trim().equals(userSkill.trim())) {
                    matchedSkills.add(jobSkill.trim());
                    found = true;
                    break;
                }
            }

            if (!found) {
                missingSkills.add(jobSkill.trim());
            }
        }

        double percentage =
                (matchedSkills.size() * 100.0) / jobSkillList.length;

        return new JobMatchResult(
                j.getTitle(),
                j.getCompany(),
                percentage,
                matchedSkills,
                missingSkills
        );
    }
}