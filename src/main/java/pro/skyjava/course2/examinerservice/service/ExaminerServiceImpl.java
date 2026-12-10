package pro.skyjava.course2.examinerservice.service;

import pro.skyjava.course2.examinerservice.exception.BadRequestException;
import pro.skyjava.course2.examinerservice.domain.Question;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

@Service
public class ExaminerServiceImpl implements ExaminerService {
    private final QuestionService questionService;
    private final Random random = new Random();


    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        if (amount <= 0) {
            throw new BadRequestException("Amount must be positive");
        }

        Collection<Question> allQuestions = questionService.getAll();
        int totalAvailable = allQuestions.size();

        if (amount > totalAvailable) {
            throw new BadRequestException ("Requested" + amount + " questions,but only " + totalAvailable + " are available"
            );
        }

        Set<Question> result = new HashSet<>();
        Question[] array = allQuestions.toArray(new Question[0]);
        while (result.size() < amount) {
            int index = random.nextInt(totalAvailable);
            result.add(array[index]);
        }

        return result;
    }
}










