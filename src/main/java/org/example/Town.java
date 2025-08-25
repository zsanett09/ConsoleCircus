package org.example;


public class Town {
    String name;
    String preferredAct;  // e.g. "Clown", "Acrobat"
    int wealth;           // affects ticket prices
    int hype;             // falls over time

    Town(String name, String preferredAct, int wealth) {
        this.name = name;
        this.preferredAct = preferredAct;
        this.wealth = wealth;
        this.hype = 100; // full excitement when you arrive
    }
}
