
package com.rc.jobassistant.service;

import org.springframework.stereotype.Service;

import com.rc.jobassistant.dao.ResumeDAO;
import com.rc.jobassistant.model.Resume;

@Service
public class ResumeService {

    private final ResumeDAO resumeDAO;

    public ResumeService(ResumeDAO resumeDAO) {
        this.resumeDAO = resumeDAO;
    }

    public int saveResume(Resume resume) {
        return resumeDAO.saveResume(resume);
    }
    public Resume getResumeById(int id) {
        return resumeDAO.getResumeById(id);
    }
}
