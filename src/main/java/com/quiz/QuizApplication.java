package com.quiz;

import com.quiz.model.Question;
import com.quiz.repository.QuestionRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.List;

@SpringBootApplication
public class QuizApplication {

    public static void main(String[] args) {
        SpringApplication.run(QuizApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(QuestionRepo repo) {
        return (args) -> {
            repo.saveAll(List.of(
                new Question(null, "Java is a ... ?", "Language", "Coffee", "Island", 1, -1),
                new Question(null, "Correct syntax for main method?", "public static void main", "void main", "static void main", 1, -1),
                new Question(null, "Is Java Object Oriented?", "Yes", "No", "Partially", 1, -1),
                new Question(null, "Size of int in Java?", "2 bytes", "4 bytes", "8 bytes", 2, -1),
                new Question(null, "Default value of boolean?", "true", "false", "null", 2, -1),
                new Question(null, "Which is not a keyword?", "class", "interface", "hello", 3, -1),
                new Question(null, "Method to print in Java?", "sout", "System.out.println", "print", 2, -1),
                new Question(null, "Extension of Java file?", ".js", ".java", ".txt", 2, -1)
            ));
        };
    }
}