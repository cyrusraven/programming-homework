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
        this.mutableClass = new MutableClass(mutableClass);
        this.name = name;
    }

    public MutableClass getMutableClass() {
        return new MutableClass(this.mutableClass);
    }

    public String getName() {
        return name;
    }
}
