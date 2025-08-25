package org.example;

public class Gift {
   private String name;

    Gift(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }

    public String getName(){
        return name;
    }

}
