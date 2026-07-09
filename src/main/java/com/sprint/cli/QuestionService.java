package com.sprint.cli;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.Map;
public class QuestionService {
    private final String baseUrl; private final HttpGetter http; private final ObjectMapper mapper = new ObjectMapper();
    public QuestionService(String baseUrl, HttpGetter http) { this.baseUrl = baseUrl; this.http = http; }
    public void printAllQuestions() throws Exception {
        print("1. What airports are in each city?", "/api/questions/airports-by-city");
        print("2. What aircraft has each passenger flown on?", "/api/questions/aircraft-by-passenger");
        print("3. What airports does each aircraft take off from and land at?", "/api/questions/airports-by-aircraft");
        print("4. What airports have passengers used?", "/api/questions/airports-used-by-passengers");
    }
    private void print(String title, String path) throws Exception {
        System.out.println("\n" + title);
        String json = http.get(baseUrl + path);
        Map<String, List<String>> data = mapper.readValue(json, new TypeReference<>() {});
        data.forEach((name, items) -> System.out.println(name + ": " + String.join(", ", items)));
    }
}
