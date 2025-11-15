package ru.examples.threads.service;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class MyService {

    @Async
    public void asyncMethod() {
        System.out.println("Асинхронный метод выполняется в потоке: "
                + Thread.currentThread().getName());
    }
}
