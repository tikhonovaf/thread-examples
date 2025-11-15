package ru.examples.threads.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.examples.threads.service.MyServiceCallable;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@RestController
public class MyControllerCallable {

    private final MyServiceCallable myService;

    public MyControllerCallable(MyServiceCallable myService) {
        this.myService = myService;
    }

    @GetMapping("/async-all")
    public CompletableFuture<List<String>> getAllResults() {
        CompletableFuture<String> f1 = myService.asyncMethod1();
        CompletableFuture<String> f2 = myService.asyncMethod2();
        CompletableFuture<String> f3 = myService.asyncMethod3();

        // объединяем все задачи
        return CompletableFuture.allOf(f1, f2, f3)
                .thenApply(v -> List.of(f1.join(), f2.join(), f3.join()));
    }
}
