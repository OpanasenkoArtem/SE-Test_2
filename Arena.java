package Test_2;

import java.util.ArrayList;
import java.util.List;

/**
 * Observer Pattern: Interface for receiving notifications.
 */
interface Observer {
    void update(String message);
}

interface ArenaMediator {
    void sendActionMessage(String message, Character sender);
    void notifyAttack(Character attacker, Character target);
}

class Player implements Observer {
    private String nickname;

    public Player(String nickname) {
        this.nickname = nickname;
    }

    @Override
    public void update(String message) {
        System.out.println("[Notification for " + nickname + "]: " + message);
    }
}

public class Arena implements ArenaMediator {
    private List<Observer> players = new ArrayList<>();
    private List<Character> characters = new ArrayList<>();


    public void registerPlayer(Observer player) {
        players.add(player);
    }

    public void addCharacter(Character character) {
        characters.add(character);
        notifyObservers("A new hero has entered the arena: " + character.getName() +
                " (" + character.getClass().getSimpleName() + ")");
    }

    private void notifyObservers(String message) {
        for (Observer player : players) {
            player.update(message);
        }
    }


    @Override
    public void sendActionMessage(String message, Character sender) {
        System.out.println("[Arena Info]: " + sender.getName() + " " + message);
    }

    @Override
    public void notifyAttack(Character attacker, Character target) {
        System.out.println("[Battle]: " + attacker.getName() + " attacks " + target.getName() +
                " (Power: " + attacker.getAttackPower() + ")!");
        target.takeDamage(attacker.getAttackPower());
    }
}