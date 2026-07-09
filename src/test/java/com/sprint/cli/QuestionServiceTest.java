package com.sprint.cli;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class QuestionServiceTest {
    @Test
    void printsAllFourAnswersAndUsesExactlyFourGetRequests() throws Exception {
        HttpGetter http = mock(HttpGetter.class);
        when(http.get(anyString())).thenReturn("{\"Test\":[\"One\",\"Two\"]}");
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream oldOut = System.out;
        System.setOut(new PrintStream(out));
        new QuestionService("http://localhost:8080", http).printAllQuestions();
        System.setOut(oldOut);
        String text = out.toString();
        assertTrue(text.contains("1. What airports are in each city?"));
        assertTrue(text.contains("4. What airports have passengers used?"));
        verify(http, times(4)).get(anyString());
    }
}
