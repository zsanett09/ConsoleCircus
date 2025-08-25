package org.example;

import org.example.Gift;
import org.example.Performer;
import org.example.Town;

import java.util.*;

public class CircusGame {
    static Scanner scanner = new Scanner(System.in);

    List<Performer> troupe = new ArrayList<>();
    List<String> inventory = new ArrayList<>();
    int money = 50;
    int fame = 0;
    int day = 1;
    String currentTown = "Riverton";
    Random random = new Random();

    void startGame() {
        // Start with two performers
        troupe.add(Performer.randomPerformer("Bobo", "Clown", 3));
        troupe.add(Performer.randomPerformer("Lina", "Acrobat", 2));

        while (true) {
            System.out.println("\n=== Day " + day + " in " + currentTown + " ===");
            System.out.println("Money: $" + money + " | Fame: " + fame);
            System.out.println("Inventory: " + (inventory.isEmpty() ? "Empty" : inventory));
            System.out.println("\nYour troupe:");
            for (int i = 0; i < troupe.size(); i++) {
                Performer p = troupe.get(i);
                System.out.println((i + 1) + ". " + p.name + " (" + p.role +
                        ") Skill:" + p.skill + " Fatigue:" + p.fatigue +
                        " Morale:" + p.morale + " [Fav Gift: " + p.favoriteGift + "]");
            }

            System.out.println("\nChoose an action:");
            System.out.println("1. Recruit new performer (cost $20)");
            System.out.println("2. Train a performer");
            System.out.println("3. Put on a show (ends the day)");
            System.out.println("4. Rest performers");
            System.out.println("5. Travel to new town (ends the day)");
            System.out.println("6. Forage in forest");
            System.out.println("7. Give gift to performer");
            System.out.println("8. Quit");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1 -> recruit();
                case 2 -> train();
                case 3 -> { performShow(); endDay(); }
                case 4 -> restTroupe();
                case 5 -> { travel(); endDay(); }
                case 6 -> forage();
                case 7 -> giveGift();
                case 8 -> { System.out.println("Game Over!"); return; }
            }
        }
    }

    void recruit() {
        if (money < 20) {
            System.out.println("Not enough money to recruit!");
            return;
        }
        money -= 20;
        String[] roles = {"Clown", "Acrobat", "Strongman", "Animal Tamer"};
        String role = roles[random.nextInt(roles.length)];
        String name = "Performer" + (troupe.size() + 1);
        int skill = 1 + random.nextInt(4);
        Performer newP = Performer.randomPerformer(name, role, skill);
        troupe.add(newP);
        System.out.println(name + " the " + role + " has joined your circus! Fav gift: " + newP.favoriteGift);
    }

    void train() {
        System.out.println("Choose performer to train:");
        for (int i = 0; i < troupe.size(); i++) {
            System.out.println((i + 1) + ". " + troupe.get(i).name);
        }
        int idx = scanner.nextInt() - 1;
        if (idx >= 0 && idx < troupe.size()) {
            Performer p = troupe.get(idx);
            p.train();
            System.out.println(p.name + " trained! Skill now " + p.skill);
        }
    }

    void performShow() {
        System.out.println("The circus performs tonight!");
        int totalSkill = 0;
        for (Performer p : troupe) {
            p.perform();
            totalSkill += p.skill - p.fatigue;
        }
        int audience = 10 + random.nextInt(20);
        int moneyEarned = Math.max(0, totalSkill + audience);
        int fameEarned = Math.max(0, totalSkill / 2);

        money += moneyEarned;
        fame += fameEarned;

        System.out.println("The audience loved it! You earned $" + moneyEarned + " and " + fameEarned + " fame.");
    }

    void restTroupe() {
        for (Performer p : troupe) {
            p.rest();
        }
        System.out.println("The troupe rests for the day.");
    }

    void travel() {
        String[] towns = {"Riverton", "Oakvale", "Stoneford", "Meadowbrook"};
        currentTown = towns[random.nextInt(towns.length)];
        System.out.println("You travel to " + currentTown + ".");
    }

    void forage() {
        List<String> gifts = List.of("Shiny Rock", "Feather", "Wild Berry", "Wood Carving");
        String found = gifts.get(random.nextInt(gifts.size()));
        inventory.add(found);
        System.out.println("You foraged in the forest and found: " + found);
    }

    void giveGift() {
        if (inventory.isEmpty()) {
            System.out.println("You have no gifts to give!");
            return;
        }
        System.out.println("Choose performer to gift:");
        for (int i = 0; i < troupe.size(); i++) {
            System.out.println((i + 1) + ". " + troupe.get(i).name);
        }
        int performerIdx = scanner.nextInt() - 1;
        if (performerIdx < 0 || performerIdx >= troupe.size()) return;

        System.out.println("Choose gift to give:");
        for (int i = 0; i < inventory.size(); i++) {
            System.out.println((i + 1) + ". " + inventory.get(i));
        }
        int giftIdx = scanner.nextInt() - 1;
        if (giftIdx < 0 || giftIdx >= inventory.size()) return;

        String gift = inventory.remove(giftIdx);
        Performer p = troupe.get(performerIdx);
        p.receiveGift(gift);
    }

    void endDay() {
        day++;
        triggerRandomEvent();
    }

    void triggerRandomEvent() {
        int chance = random.nextInt(100);
        if (chance < 30) { // 30% chance of event
            int eventType = random.nextInt(5);
            switch (eventType) {
                case 0 -> { // Money found
                    int amount = 10 + random.nextInt(20);
                    money += amount;
                    System.out.println("Random Event: You found $" + amount + " on the road!");
                }
                case 1 -> { // Money lost
                    int loss = 5 + random.nextInt(15);
                    money = Math.max(0, money - loss);
                    System.out.println("Random Event: Pickpockets stole $" + loss + " from your circus!");
                }
                case 2 -> { // Morale boost
                    Performer p = troupe.get(random.nextInt(troupe.size()));
                    p.morale = Math.min(100, p.morale + 15);
                    System.out.println("Random Event: " + p.name + " had a small personal victory! Morale +15.");
                }
                case 3 -> { // Fame boost
                    int fameGain = 5 + random.nextInt(10);
                    fame += fameGain;
                    System.out.println("Random Event: Local noble praised your circus! Fame +" + fameGain + ".");
                }
                case 4 -> { // Random gift found
                    List<String> gifts = List.of("Shiny Rock", "Feather", "Wild Berry", "Wood Carving");
                    String found = gifts.get(random.nextInt(gifts.size()));
                    inventory.add(found);
                    System.out.println("Random Event: You found a gift in town! " + found);
                }
            }
        }
    }


}
