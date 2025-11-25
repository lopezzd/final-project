package Domain.Character;

import Domain.Inventory.Inventory;
import Domain.Item.Effect;
import Domain.Item.Item;

public abstract class Character {
    private String name;
    private int health;
    private int maxHealth;
    private int damage;
    private int defense;
    private int level;
    private Inventory inventory;

    private int attackBuffTurns = 0;
    private int defenseBuffTurns = 0;

    public Character(String name, int health, int damage, int defense, int level, Inventory inventory) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.damage = damage;
        this.defense = defense;
        this.level = level;
        this.inventory = inventory;
    }

    public Character(String name, int health, int damage, int defense, int level) {
        this(name, health, damage, defense, level, new Inventory(10));
    }

    public Character(Character other) {
        this.name = other.name;
        this.health = other.health;
        this.maxHealth = other.maxHealth;
        this.damage = other.damage;
        this.defense = other.defense;
        this.level = other.level;
        this.inventory = new Inventory(other.inventory); // Cópia profunda do inventário
        this.attackBuffTurns = other.attackBuffTurns;
        this.defenseBuffTurns = other.defenseBuffTurns;
    }

    public abstract void attack(Character target);

    public void takeDamage(int damage) {
        int currentDefense = getDefense();
        int actualDamage = Math.max(0, damage - currentDefense);
        this.health -= actualDamage;
        if (this.health < 0) {
            this.health = 0;
        }
        System.out.printf("%s recebeu %d de dano. Vida atual: %d/%d%n",
                this.name, actualDamage, this.health, this.maxHealth);
    }

    public boolean isAlive() {
        return this.health > 0;
    }

    public void useItem(Item item) {
        System.out.printf("%s usa o item: %s.%n", this.name, item.getName());
        switch (item.getEffect()) {
            case HEAL:
                int healAmount = 25; // Valor de cura fixo para poções
                this.setHealth(this.getHealth() + healAmount);
                System.out.printf("Recuperou %d de vida. Vida atual: %d/%d%n",
                        healAmount, this.health, this.maxHealth);
                break;
            case ATTACK_BUFF:
                int buffAmount = 5;
                this.attackBuffTurns = 3;
                System.out.printf("Seu ataque foi aumentado em %d por %d turnos!%n",
                        buffAmount, this.attackBuffTurns);
                break;
            case DEFENSE_BUFF:
                int defenseBuffAmount = 5;
                this.defenseBuffTurns = 3;
                System.out.printf("Sua defesa foi aumentada em %d por %d turnos!%n",
                        defenseBuffAmount, this.defenseBuffTurns);
                break;
            case DAMAGE:
                System.out.println("Este item deve ser usado em um alvo!");
                break;
            case OTHER:
            default:
                System.out.println("O item não tem um efeito utilizável neste momento.");
                break;
        }
    }

    public void endTurn() {
        if (attackBuffTurns > 0) {
            attackBuffTurns--;
            if (attackBuffTurns == 0) {
                System.out.printf("O buff de ataque de %s acabou!%n", getName());
            }
        }
        if (defenseBuffTurns > 0) {
            defenseBuffTurns--;
            if (defenseBuffTurns == 0) {
                System.out.printf("O buff de defesa de %s acabou!%n", getName());
            }
        }
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = Math.min(health, this.maxHealth);
    }

    public int getMaxHealth() {
        return maxHealth;
    }
    public int getDamage() {
        int currentDamage = this.damage;
        if (attackBuffTurns > 0) {
            currentDamage += 5;
        }
        return currentDamage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getDefense() {
        int currentDefense = this.defense;
        if (defenseBuffTurns > 0) {
            currentDefense += 5;
        }
        return currentDefense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }
}
