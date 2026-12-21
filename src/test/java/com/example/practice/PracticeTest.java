package com.example.practice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PracticeTest {
    @Autowired TestRestTemplate client;

    @Test
    void greeting() {
        assertThat(client.getForObject("/?name=Java", String.class)).isEqualTo("Hello, Java!");
    }

    @Test
    void createAndList() {
        var request = new TodoController.CreateTodo("Learn Java");
        var todo = client.postForObject("/todos", request, Todo.class);
        assertThat(todo.title()).isEqualTo("Learn Java");
        assertThat(client.getForObject("/todos", Todo[].class)).contains(todo);
    }

    @Test
    void rejectBlankTitle() {
        var request = new TodoController.CreateTodo(" ");
        assertThat(client.postForEntity("/todos", request, String.class).getStatusCode().value()).isEqualTo(400);
    }
}
