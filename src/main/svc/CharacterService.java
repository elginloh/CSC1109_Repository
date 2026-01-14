package main.svc;
import main.model.Character;

public class CharacterService {
    public Character adjustBalances(Character character, int amount) {
        int balance = character.getBalance();
        balance += amount;
        character.setBalance(balance);
        return character;
    }

    public Character adjustHappiness(Character character, int amount) {
        int happiness = character.getHappiness();
        happiness += amount;
        character.setHappiness(happiness);
        return character;
    }

    public Character adjustEnergy(Character character, int amount) {
        int energy = character.getEnergy();
        energy += amount;
        character.setEnergy(energy);
        return character;
    }

    public Character adjustHunger(Character character, int amount) {
        int hunger = character.getHunger();
        hunger += amount;
        character.setHunger(hunger);
        return character;
    }
}
