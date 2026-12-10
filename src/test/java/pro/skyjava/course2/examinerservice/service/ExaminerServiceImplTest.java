package pro.skyjava.course2.examinerservice.service;

import pro.skyjava.course2.examinerservice.exception.BadRequestException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pro.skyjava.course2.examinerservice.domain.Question;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ExaminerServiceImplTest {


    @Mock
    private QuestionService questionService;

    @InjectMocks
    private ExaminerServiceImpl examinerService;

    @Test
    void getQuestions_returnsExactlyAmount() {
        when(questionService.getAll()).thenReturn(List.of(
                new Question("Q1","A1"),
                new Question("Q2","A2"),
                new Question("Q3","A3"),
                new Question("Q4","A4"),
                new Question("Q5","A5")
        ));

        Collection<Question> result = examinerService.getQuestions(3);

        assertEquals(3, result.size());
        assertEquals(3,new HashSet<>(result).size());
        result.forEach(q -> assertTrue(
                List.of("Q1", "Q2", "Q3", "Q4", "Q5").contains(q.getQuestion())

        ));
    }

    @Test
    void getQuestions_whenAmountEqualsTotal_returnsAllUnique() {
        when(questionService.getAll()).thenReturn(List.of(
                new Question("Q1","A1"),
                new Question("Q2","A2")
        ));

        Collection<Question> result = examinerService.getQuestions(2);

        assertEquals(2, result.size());
        assertEquals(2, new HashSet<>(result).size());
    }

    @Test
    void getQuestions_whenAmountGreaterThanAvailable_throwsBadRequest() {
        when(questionService.getAll()).thenReturn(List.of(
                new Question("Q1","A1"),
                new Question("Q2","A2")
        ));

        assertThrows(BadRequestException.class, () -> examinerService.getQuestions(5));

    }

    @Test
    void getQuestions_whenAmountIsZero_throwsBadRequest() {
        assertThrows(BadRequestException.class, () -> examinerService.getQuestions(0));
    }
}
