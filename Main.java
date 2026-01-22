package Test_2;

public class Main {
    public static void main(String[] args) {
        Arena arena = new Arena();

        arena.registerPlayer(new Player("Player"));
        arena.registerPlayer(new Player("Admin"));

        System.out.println("Game Started");

        Factories warriorFactory = new WarriorFactory();
        Factories mageFactory = new MageFactory();
        Factories archerFactory = new ArcherFactory();

        Character c1 = warriorFactory.createCharacter("Arthur", arena);
        arena.addCharacter(c1);

        Character c2 = mageFactory.createCharacter("Merlin", arena);
        arena.addCharacter(c2);

        Character c3 = archerFactory.createCharacter("Robin", arena);
        arena.addCharacter(c3);

        System.out.println("\nActions & Interactions");

        c1.move(5, 5);

        c2.attack(c1);
        c3.attack(c2);
        c1.attack(c3);
    }
}