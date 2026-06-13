package ru.aston.hometask;

public class MutableClass implements Cloneable {
    private String name;

    public MutableClass(String name) {
        this.name = name;
    }

    public MutableClass clone() {
        try {
            return (MutableClass) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
