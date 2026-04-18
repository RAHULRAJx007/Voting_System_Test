package com.test.voting_system.controller;

import com.test.voting_system.model.Vote;
import com.test.voting_system.service.VoteService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
public class VoteController {

    @Autowired
    private VoteService voteService;

    @GetMapping("/")
    public String home(HttpSession session, Model model) {
        if (session.getAttribute("voted") != null) {
            return "redirect:/result";
        }
        model.addAttribute("vote", new Vote());
        return "index";
    }

    @PostMapping("/vote")
    public String vote(@ModelAttribute Vote vote, HttpSession session) throws Exception {
        if (session.getAttribute("voted") != null) {
            return "redirect:/result";
        }
        voteService.saveVote(vote.getActor());
        session.setAttribute("voted", true);
        session.setMaxInactiveInterval(3600);
        return "redirect:/result";
    }

    @GetMapping("/result")
    public String result(Model model) throws Exception {
        Map<String, Integer> results = voteService.getResults();
        model.addAttribute("results", results);
        return "result";
    }
}