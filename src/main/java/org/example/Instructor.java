package org.example;

public class Instructor implements User {
    @Override
    public void talk(User user) {
        System.out.println("Instructor is talking to the user.");
    }
    public void sleep() {
        System.out.println("Instructor is sleeping.");
    }
}
