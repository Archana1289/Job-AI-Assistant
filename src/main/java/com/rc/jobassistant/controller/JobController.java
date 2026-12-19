
package com.rc.jobassistant.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rc.jobassistant.model.job;
import com.rc.jobassistant.model.User;
import com.rc.jobassistant.model.JobMatchResult;

import com.rc.jobassistant.service.JobService;
import com.rc.jobassistant.service.UserService;
import com.rc.jobassistant.service.JobMatchingService;
import com.rc.jobassistant.service.SkillRecommendationService;
import com.rc.jobassistant.service.AIService;
import com.rc.jobassistant.service.ResumeService;
import com.rc.jobassistant.service.ResumeTextExtractor;
import com.rc.jobassistant.model.Resume;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;
    private final UserService userService;
    private final JobMatchingService jobMatchingService;
    private final SkillRecommendationService skillRecommendationService;
    private final AIService aiService;
    private final ResumeService resumeService;
    private final ResumeTextExtractor resumeTextExtractor;

    public JobController(JobService jobService,
            UserService userService,
            JobMatchingService jobMatchingService,
            SkillRecommendationService skillRecommendationService,
            AIService aiService,
            ResumeService resumeService,
            ResumeTextExtractor resumeTextExtractor) {

        this.jobService = jobService;
        this.userService = userService;
        this.jobMatchingService = jobMatchingService;
        this.skillRecommendationService = skillRecommendationService;
        this.aiService = aiService;
        this.resumeService = resumeService;
        this.resumeTextExtractor = resumeTextExtractor;
    }

    // POST - Add Job
    @PostMapping
    public String addJob(@RequestBody job job) {

        int result = jobService.saveJob(job);

        if (result > 0) {
            return "Job added successfully!";
        }

        return "Job addition failed!";
    }

    // GET - Get All Jobs
    @GetMapping
    public List<job> getAllJobs() {

        return jobService.getAllJobs();
    }

    // GET - Get Job By ID
    @GetMapping("/{id}")
    public ResponseEntity<job> getJobById(@PathVariable int id) {

        job j = jobService.getJobById(id);

        if (j == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(j);
    }

    // PUT - Update Job
    @PutMapping("/{id}")
    public String updateJob(@PathVariable int id,
                            @RequestBody job j) {

        int result = jobService.updateJob(id, j);

        if (result > 0) {
            return "Job updated successfully!";
        }

        return "Job not found!";
    }

    // DELETE - Delete Job
    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable int id) {

        int result = jobService.deleteJob(id);

        if (result > 0) {
            return "Job deleted successfully!";
        }

        return "Job not found!";
    }

    // GET - Match Jobs With User Skills
    @GetMapping("/match/{userId}")
    public ResponseEntity<?> matchJobs(@PathVariable int userId) {

        User user = userService.getUserById(userId);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        List<job> jobs = jobService.getAllJobs();

        List<JobMatchResult> results = new ArrayList<>();

        for (job j : jobs) {

            JobMatchResult result =
                    jobMatchingService.calculateMatch(
                            user.getSkills(),
                            j
                    );

            results.add(result);
        }

        return ResponseEntity.ok(results);
    }

@GetMapping("/skill-gap/{userId}")
public ResponseEntity<?> getSkillGap(@PathVariable int userId) {

    User user = userService.getUserById(userId);

    if (user == null) {
        return ResponseEntity.notFound().build();
    }

    List<job> jobs = jobService.getAllJobs();

    List<JobMatchResult> skillGaps = new ArrayList<>();

    for (job j : jobs) {

        JobMatchResult result = jobMatchingService.calculateMatch(
                user.getSkills(), j);

        if (!result.getMissingSkills().isEmpty()) {
            skillGaps.add(result);
        }
    }

    return ResponseEntity.ok(skillGaps);
}
@GetMapping("/recommendations/{userId}")
public ResponseEntity<?> getSkillRecommendations(
        @PathVariable int userId) {

    User user = userService.getUserById(userId);

    if (user == null) {
        return ResponseEntity.notFound().build();
    }

    List<job> jobs = jobService.getAllJobs();

    List<Map<String, String>> recommendations = new ArrayList<>();

    for (job j : jobs) {

        JobMatchResult result = jobMatchingService.calculateMatch(
                user.getSkills(), j);

        for (String missingSkill : result.getMissingSkills()) {

            Map<String, String> recommendation =
                    skillRecommendationService.getRecommendations(missingSkill);

            recommendations.add(recommendation);
        }
    }

    return ResponseEntity.ok(recommendations);
}

//AI Job Recommendations
@GetMapping("/ai-recommend/{resumeId}")
public ResponseEntity<?> aiJobRecommendations(
     @PathVariable int resumeId) {

 try {
     Resume resume = resumeService.getResumeById(resumeId);

     if (resume == null) {
         return ResponseEntity.notFound().build();
     }

     String resumeText =
             resumeTextExtractor.extractText(resume.getFilePath());

     if (resumeText == null || resumeText.isBlank()) {
         return ResponseEntity.badRequest()
                 .body("No text found in resume!");
     }

     List<job> jobs = jobService.getAllJobs();

     if (jobs.isEmpty()) {
         return ResponseEntity.ok("No jobs available!");
     }

     StringBuilder jobsText = new StringBuilder();

     for (job j : jobs) {

         jobsText.append("\nJob Title: ")
                 .append(j.getTitle());

         jobsText.append("\nCompany: ")
                 .append(j.getCompany());

         jobsText.append("\nLocation: ")
                 .append(j.getLocation());

         jobsText.append("\nDescription: ")
                 .append(j.getDescription());

         jobsText.append("\nRequired Skills: ")
                 .append(j.getRequiredSkills());

         jobsText.append("\nSalary: ")
                 .append(j.getSalary());

         jobsText.append("\n-------------------\n");
     }

     String recommendations =
             aiService.recommendJobs(
                     resumeText,
                     jobsText.toString()
             );

     return ResponseEntity.ok(recommendations);

 } catch (Exception e) {
     return ResponseEntity.internalServerError()
             .body("Error generating job recommendations: "
                     + e.getMessage());
 }
}

}
