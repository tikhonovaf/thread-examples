package ru.examples.threads.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.examples.threads.service.MyService;

@RestController
public class MyController {

    private final MyService myService;

    public MyController(MyService myService) {
        this.myService = myService;
    }

    @GetMapping("/start-async")
    public String startAsync() {
        myService.asyncMethod(); // вызов асинхронного метода
        return "Метод запущен асинхронно!";
    }
}
