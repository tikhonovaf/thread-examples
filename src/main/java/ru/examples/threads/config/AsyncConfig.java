package ru.examples.threads.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

@Configuration
public class AsyncConfig {

    @Bean(name = "taskExecutor")
    public Executor taskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(4);      // минимальное число потоков
        executor.setMaxPoolSize(5);      // максимальное число потоков
        executor.setQueueCapacity(25);    // очередь задач
        executor.setThreadNamePrefix("MyAsync-");
        executor.initialize();
        return executor;
    }

        @Bean(name = "fastExecutor")
        public Executor fastExecutor() {
            ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
            executor.setCorePoolSize(5);
            executor.setMaxPoolSize(10);
            executor.setQueueCapacity(20);
            executor.setThreadNamePrefix("Fast-");
            executor.initialize();
            return executor;
        }

        @Bean(name = "slowExecutor")
        public Executor slowExecutor() {
            ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
            executor.setCorePoolSize(2);
            executor.setMaxPoolSize(4);
            executor.setQueueCapacity(10);
            executor.setThreadNamePrefix("Slow-");
            executor.initialize();
            return executor;
        }
    }

