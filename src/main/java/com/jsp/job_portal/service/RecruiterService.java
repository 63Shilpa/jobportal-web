package com.jsp.job_portal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.jsp.job_portal.dto.Recruiter;
import com.jsp.job_portal.helper.AES;
import com.jsp.job_portal.repository.JobSeekerRepository;
import com.jsp.job_portal.repository.RecruiterRepository;

import jakarta.servlet.http.HttpSession;

@Service
public class RecruiterService {

    @Autowired
    JobSeekerRepository jobSeekerRepository;
    @Autowired
    RecruiterRepository recruiterRepository;

    public String register(Recruiter recruiter, BindingResult result, HttpSession session) {
        if (!recruiter.getPassword().equals(recruiter.getConfirmPassword()))
            result.rejectValue("confirmPassword", "error.confirmPassword", "* Password Missmatch");
        if (jobSeekerRepository.existsByEmail(recruiter.getEmail())
                || recruiterRepository.existsByEmail(recruiter.getEmail()))
            result.rejectValue("email", "error.email", "* Email Already Exists");
        if (jobSeekerRepository.existsByMobile(recruiter.getMobile())
                || recruiterRepository.existsByMobile(recruiter.getMobile()))
            result.rejectValue("mobile", "error.mobile", "* Mobile Already Exists");

        if (result.hasErrors())
            return "recruiter-register.html";
        else {
            recruiter.setVerified(true);
            recruiter.setPassword(AES.encrypt(recruiter.getPassword()));
            recruiterRepository.save(recruiter);
            session.setAttribute("success", "Registration successful. You can now log in.");
            return "redirect:/";
        }

	}

}

  