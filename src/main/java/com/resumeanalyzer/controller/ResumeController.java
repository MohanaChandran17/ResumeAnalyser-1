package com.resumeanalyzer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.resumeanalyzer.entity.Resume;
import com.resumeanalyzer.repository.ResumeRepository;

@Controller
public class ResumeController {

    @Autowired
    private ResumeRepository repo;

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("resume", new Resume());

        return "index";
    }

    @PostMapping("/save")
    public String saveResume(Resume resume) {

        repo.save(resume);

        return "success";
    }

    @GetMapping("/resumes")
    public String viewResumes(Model model) {

        model.addAttribute("resumes", repo.findAll());

        return "all-resumes";
    }
}