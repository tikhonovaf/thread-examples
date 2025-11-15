package ru.examples.threads.service;


import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class MyServiceCallable {

    @Async
    // По умолчанию Spring ищет бин с именем taskExecutor.
    public CompletableFuture<String> asyncMethod1() {
        try {
            System.out.println("asyncMethod1 запущен в отдельном потоке: "
                    + Thread.currentThread().getName());
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return CompletableFuture.completedFuture("Результат 1 из потока: " + Thread.currentThread().getName());
    }

    @Async
    public CompletableFuture<String> asyncMethod2() {
        try {
            System.out.println("asyncMethod2 запущен в отдельном потоке: "
                    + Thread.currentThread().getName());
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return CompletableFuture.completedFuture("Результат 2 из потока: " + Thread.currentThread().getName());
    }

    @Async
    public CompletableFuture<String> asyncMethod3() {
        try {
            System.out.println("asyncMethod3 запущен в отдельном потоке: "
                    + Thread.currentThread().getName());
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return CompletableFuture.completedFuture("Результат 3 из потока: " + Thread.currentThread().getName());
    }

    @Async("fastExecutor")
    public void fastTask() {
        System.out.println("Быстрая задача выполняется в потоке: " + Thread.currentThread().getName());
    }

    @Async("slowExecutor")
    public void slowTask() {
        System.out.println("Медленная задача выполняется в потоке: " + Thread.currentThread().getName());
    }
}

