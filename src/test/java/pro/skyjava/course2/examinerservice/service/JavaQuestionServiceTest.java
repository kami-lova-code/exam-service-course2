package pro.skyjava.course2.examinerservice.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pro.skyjava.course2.examinerservice.exception.QuestionNotFoundException;
import pro.skyjava.course2.examinerservice.domain.Question;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

public class JavaQuestionServiceTest {

    private JavaQuestionService service;

    @BeforeEach
    void setUp() {
        service = new JavaQuestionService();
    }
    @Test
    void add_addsQuestions() {
        Question added = service.add(new Question("Что такое ООП","Объектно-ориентированное программирование"));


        assertNotNull(added);
        assertTrue(service.getAll().contains(added));
    }

    @Test
    void remove_deletesQuestions() {
        Question q = new Question("Что такое цикл", "Конструкция для повторения кода");
        service.add(q);

        service.remove(q);

        assertFalse(service.getAll().contains(q));
    }

    @Test
    void remove_nonExisting_throwsException() {
        Question ghost = new Question("Нет такого","И ответа нет");

        assertThrows(QuestionNotFoundException.class, () -> service.remove(ghost));
    }

    @Test
    void getAll_returnsAllAdded() {


        Question q1 = new Question("Вопрос 1", "Ответ 1");
        Question q2 = new Question("Вопрос2", "Ответ2");
        service.add(q1);
        service.add(q2);

        Collection<Question> all = service.getAll();


        assertEquals(2,all.size());
        assertTrue(all.contains(q1));
        assertTrue(all.contains(q2));
    }

    @Test
    void getRandomQuestion_returnsOneOfAdded() {
        Question q1 = new Question("Вопрос 1", "Ответ 1");
        Question q2 = new Question("Вопрос2", "Ответ2");
        service.add(q1);
        service.add(q2);

        Question random = service.getRandomQuestion();

        assertTrue(random.equals(q1) || random.equals(q2));

    }
}
