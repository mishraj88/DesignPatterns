package dev.mishraj.singleton;

import dev.mishraj.design.pattern.singleton.ThreadSafeSingleton;
import org.junit.jupiter.api.Test;

import java.util.Set;
import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.*;

class ThreadSafeSingletonTest {

    @Test
    void testSingletonBehaviorSingleThread() {
        ThreadSafeSingleton object1 = ThreadSafeSingleton.getInstance();

        ThreadSafeSingleton object2 = ThreadSafeSingleton.getInstance();

        assertSame(object1, object2, "Singleton implementation failed");

    }


    @Test
    void testSingletonBehaviorWithMultipleThreads() throws InterruptedException {
        int numberOfThreads=50;
        ExecutorService executorService = Executors.newFixedThreadPool(numberOfThreads);

        Set<ThreadSafeSingleton> instances = ConcurrentHashMap.newKeySet();

        CountDownLatch countDownLatch = new CountDownLatch(1);

        for(int i=0; i< numberOfThreads; i++){
            executorService.submit(() -> {
                try {
                    countDownLatch.await();
                    var instance = ThreadSafeSingleton.getInstance();
                    instances.add(instance);
                    System.out.println("Thread: "+Thread.currentThread().getName()+" added instance");

                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
            countDownLatch.countDown();
            System.out.println("Multithreaded access done - and instances added");
            executorService.shutdown();
            executorService.awaitTermination(5, TimeUnit.SECONDS);

            assertEquals(1, instances.size(), "Singleton implementation failed in multithreaded environment");

        }

    }

}