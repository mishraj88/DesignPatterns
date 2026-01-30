package dev.mishraj.design.pattern.singleton;

public final class ThreadSafeSingleton {

    private static volatile ThreadSafeSingleton INSTANCE;

    private ThreadSafeSingleton() {
        if(INSTANCE != null){
            throw new RuntimeException("use static getInstanceMethod");
        }
    }


    public static ThreadSafeSingleton getInstance() {
        if(INSTANCE == null){
            synchronized (ThreadSafeSingleton.class){
                if(INSTANCE == null){
                    INSTANCE = new ThreadSafeSingleton();
                }
            }
        }
        return INSTANCE;
    }


}

