package com.quiz.service;

import com.quiz.model.Question;
import com.quiz.model.QuestionForm;
import com.quiz.model.Result;
import com.quiz.repository.QuestionRepo;
import com.quiz.repository.ResultRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class QuizService {

    @Autowired
    QuestionRepo questionRepo;
    @Autowired
    ResultRepo resultRepo;

    public QuestionForm getQuestions() {
        List<Question> allQues = questionRepo.findAll();
        List<Question> qList = new ArrayList<>();
        Random random = new Random();
        for(int i=0; i<5; i++) {
            int rand = random.nextInt(allQues.size());
            qList.add(allQues.get(rand));
            allQues.remove(rand);
        }
        QuestionForm qForm = new QuestionForm();
        qForm.setQuestions(qList);
        return qForm;
    }

    public int getResult(QuestionForm qForm) {
        int correct = 0;
        for(Question q: qForm.getQuestions())
            if(q.getAns() == q.getChose())
                correct++;
        return correct;
    }

    public void saveScore(Result result) {
        resultRepo.save(result);
    }
    
    public List<Result> getTopScores() {
        return resultRepo.findAll(Sort.by(Sort.Direction.DESC, "totalCorrect"));
    }
}