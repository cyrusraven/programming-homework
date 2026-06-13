package ru.aston.hometask;

public final class ImmutableClass {
    private final String name;
    private final MutableClass mutableClass;

    public ImmutableClass(MutableClass mutableClass, String name) {
        if (mutableClass == null) {
            throw new IllegalArgumentException("MutableClass не может быть null");
        }
        if (name == null) {
            throw new IllegalArgumentException("Name не может быть null");
        }
        this.mutableClass = mutableClass.clone();
        this.name = name;
    }

    public MutableClass getMutableClass() {
        return this.mutableClass.clone();
    }

    public String getName() {
        return name;
    }
}
