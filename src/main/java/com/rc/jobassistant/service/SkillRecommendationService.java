
package com.rc.jobassistant.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class SkillRecommendationService {

    public Map<String, String> getRecommendations(
            String missingSkill) {

        Map<String, String> recommendations = new HashMap<>();

        recommendations.put("oop",
                "Learn Classes, Objects, Inheritance, Polymorphism and Abstraction.");

        recommendations.put("java",
                "Learn Java basics, Collections, Exception Handling and Multithreading.");

        recommendations.put("sql",
                "Learn Joins, Subqueries, Group By and SQL Queries.");

        recommendations.put("jdbc",
                "Learn JDBC Connection, PreparedStatement and CRUD Operations.");

        recommendations.put("spring boot",
                "Learn Spring Boot, Dependency Injection and REST APIs.");

        recommendations.put("hibernate",
                "Learn ORM, Entity Mapping and Hibernate CRUD Operations.");

        recommendations.put("mysql",
                "Learn MySQL Queries, Joins and Database Design.");

        Map<String, String> result = new HashMap<>();

        String recommendation =
                recommendations.get(missingSkill.toLowerCase());

        if (recommendation != null) {
            result.put(missingSkill, recommendation);
        }

        return result;
    }
}
