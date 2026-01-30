package dev.mishraj.design.pattern.singleton;

import java.io.Serial;
import java.io.Serializable;

public final class FullyGuardedLazyInitialisationSingleton implements Serializable {

    Long SerialVersionUID = 101010101010L;

    private static volatile FullyGuardedLazyInitialisationSingleton instance;

    // reflection protection strategy
    private FullyGuardedLazyInitialisationSingleton(){
        //to guard against reflection
        if(instance != null){
            throw new RuntimeException("use getInstance()");
        }
    }

    //to guard against multithreading
    public static FullyGuardedLazyInitialisationSingleton getInstance(){
        if(instance == null){
            synchronized (FullyGuardedLazyInitialisationSingleton.class){
                if(instance == null) {
                    instance = new FullyGuardedLazyInitialisationSingleton();
                }
            }
        }
        return instance;
    }

    //to guard against serialisation
    @Serial
    public Object readResolve(){
        return getInstance();
    }

}
