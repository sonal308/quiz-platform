package com.quiz.controller;

import com.quiz.model.QuestionForm;
import com.quiz.model.Result;
import com.quiz.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
public class MainController {

    @Autowired
    QuizService quizService;

    // FIX: Removed @Autowired and initialized manually
    Result result = new Result(); 
    Boolean submitted = false;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/quiz")
    public String quiz(@RequestParam String username, Model m, RedirectAttributes ra) {
        if(username.equals("")) {
            ra.addFlashAttribute("warning", "You must enter your name");
            return "redirect:/";
        }
        submitted = false;
        result.setUsername(username);
        
        QuestionForm qForm = quizService.getQuestions();
        m.addAttribute("qForm", qForm);
        
        return "quiz";
    }

    @PostMapping("/submit")
    public String submit(@ModelAttribute QuestionForm qForm, Model m) {
        if(!submitted) {
            result.setTotalCorrect(quizService.getResult(qForm));
            quizService.saveScore(result);
            submitted = true;
        }
        
        m.addAttribute("result", result);
        return "result";
    }

    @GetMapping("/score")
    public String score(Model m) {
        List<Result> sList = quizService.getTopScores();
        m.addAttribute("sList", sList);
        return "scoreboard";
    }
}