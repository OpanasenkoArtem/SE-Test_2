package Test_2;

/**
 * Factory Method Pattern: Interface for creating characters
 */
public interface Factories {
    Character createCharacter(String name, ArenaMediator mediator);
}


class WarriorFactory implements Factories {
    @Override
    public Character createCharacter(String name, ArenaMediator mediator) {
        return new Warrior(name, mediator);
    }
}

class MageFactory implements Factories {
    @Override
    public Character createCharacter(String name, ArenaMediator mediator) {
        return new Mage(name, mediator);
    }
}

class ArcherFactory implements Factories {
    @Override
    public Character createCharacter(String name, ArenaMediator mediator) {
        return new Archer(name, mediator);
    }
}   