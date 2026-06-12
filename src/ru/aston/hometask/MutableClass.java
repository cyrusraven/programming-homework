package ru.aston.hometask;

public class MutableClass {
    private String name;

    public MutableClass(String name) {
        this.name = name;
    }

    public MutableClass(MutableClass other) {
        this.name = other.name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
