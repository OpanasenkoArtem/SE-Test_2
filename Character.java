package Test_2;

/**
 * Abstract Character
 */
public abstract class Character {
    protected String name;
    protected int health;
    protected int attackPower;
    protected int x, y;
    protected ArenaMediator mediator;

    public Character(String name, ArenaMediator mediator, int health, int attackPower) {
        this.name = name;
        this.mediator = mediator;
        this.health = health;
        this.attackPower = attackPower;
    }

    public void move(int newX, int newY) {
        this.x = newX;
        this.y = newY;
        mediator.sendActionMessage("moved to coordinates (" + x + ", " + y + ")", this);
    }

    public void attack(Character target) {
        mediator.notifyAttack(this, target);
    }

    public void takeDamage(int amount) {
        this.health -= amount;
        if (this.health < 0) this.health = 0;
        System.out.println(this.name + " took damage. Remaining HP: " + this.health);
    }

    public String getName() { return name; }
    public int getAttackPower() { return attackPower; }
}

class Warrior extends Character {
    public Warrior(String name, ArenaMediator mediator) {
        super(name, mediator, 150, 20);
    }
}

class Mage extends Character {
    public Mage(String name, ArenaMediator mediator) {
        super(name, mediator, 100, 40);
    }
}

class Archer extends Character {
    public Archer(String name, ArenaMediator mediator) {
        super(name, mediator, 120, 30);
    }
}