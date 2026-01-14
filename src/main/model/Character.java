package main.model;

import main.svc.CharacterService;

public class Character {
    private int balance;
    private int happiness;
    private int energy;
    private int hunger;

    private CharacterService characterService;

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public int getHappiness() {
        return happiness;
    }

    public void setHappiness(int happiness) {
        this.happiness = happiness;
    }

    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
    }

    public int getHunger() {
        return hunger;
    }

    public void setHunger(int hunger) {
        this.hunger = hunger;
    }

    public Character(int initialBalance) {
        this.balance = initialBalance;
    }
}
