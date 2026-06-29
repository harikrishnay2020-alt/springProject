package com.example.demo.controller;

import com.example.demo.model.userform;
import com.example.demo.repository.submissionrepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


public class formcontroller 
{
    private final submissionrepository submission;

    public formcontroller(submissionrepository submission)
    {
        this.submission=submission;
    }
    @GetMapping("/")
    public String ShowForm(Model model)
    {
        model.addAttribute("userform",new userform());
        return "form";
    }
    public String submitform(@ModelAttribute("form") userform form,Model model)
    {
        submission.save(form);
        model.addAttribute("submittedData",form);
        return "Success";
    }
}