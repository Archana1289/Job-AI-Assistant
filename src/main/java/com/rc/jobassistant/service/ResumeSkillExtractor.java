
package com.rc.jobassistant.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ResumeSkillExtractor {

    public List<String> extractSkills(String resumeText) {

        List<String> skills = new ArrayList<>();

        String text = resumeText.toLowerCase();

        String[] skillList = {
            "java",
            "sql",
            "jdbc",
            "spring boot",
            "spring core",
            "hibernate",
            "jpa",
            "mysql",
            "javascript",
            "html",
            "css",
            "react",
            "kotlin",
            "android",
            "firebase",
            "git",
            "github",
            "oop",
            "collections",
            "data structures",
            "algorithms",
            "exception handling",
            "rest apis",
            "postman",
            "eclipse",
            "vs code",
            "data structures and algorithms"
        };

        for (String skill : skillList) {
            if (text.contains(skill)) {
                skills.add(skill);
            }
        }

        return skills;
    }
}