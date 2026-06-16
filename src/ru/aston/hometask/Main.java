package ru.aston.hometask;

public class Main {
    public static void main(String[] args) {
        MutableClass mutableClass = new MutableClass("Изменяемый класс");
        ImmutableClass immutableClass = new ImmutableClass(mutableClass, "Неизменяемый класс");

        System.out.println("Начальное состояние");
        System.out.println("ImmutableClass: " + immutableClass.getMutableClass().getName());

        MutableClass changed = immutableClass.getMutableClass();
        changed.setName("Изменено через геттер!");
        System.out.println("ImmutableClass: " + immutableClass.getMutableClass().getName());
    }
}
