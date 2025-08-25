package org.example;

import org.example.Gift;

import java.util.List;
import java.util.Random;

public class Performer {
    String name;
    String role;
    int skill;
    int fatigue;
    int morale;
    String favoriteGift;

    public Performer(String name, String role, int skill, String favoriteGift) {
        this.name = name;
        this.role = role;
        this.skill = skill;
        this.fatigue = 0;
        this.morale = 100;
        this.favoriteGift = favoriteGift;
    }

    public void rest() {
        fatigue = Math.max(0, fatigue - 2);
        morale = Math.min(100, morale + 5);
    }

    public void perform() {
        fatigue += 2;
        morale -= 5;
    }

    public void train() {
        skill++;
        morale -= 5;
    }

    public void receiveGift(String gift) {
        if (gift.equals(favoriteGift)) {
            morale = Math.min(100, morale + 20);
            System.out.println(name + " loved the " + gift + "! Morale greatly increased!");
        } else {
            morale = Math.min(100, morale + 10);
            System.out.println(name + " appreciated the " + gift + ". Morale increased.");
        }
    }

    // Helper method to generate a random performer with a favorite gift
    public static Performer randomPerformer(String name, String role, int skill) {
        List<String> gifts = List.of("Shiny Rock", "Feather", "Wild Berry", "Wood Carving");
        String fav = gifts.get(new Random().nextInt(gifts.size()));
        return new Performer(name, role, skill, fav);
    }
}
