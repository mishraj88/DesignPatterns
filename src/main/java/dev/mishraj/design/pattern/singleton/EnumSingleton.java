package dev.mishraj.design.pattern.singleton;

public enum EnumSingleton {
    ENUM_SINGLETON;

    public EnumSingleton getInstance(){
        return ENUM_SINGLETON;
    }
}
