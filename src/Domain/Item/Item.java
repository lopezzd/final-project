package Domain.Item;

import java.util.Objects;

public class Item implements Comparable<Item> {
    private final String name;
    private final String description;
    private final Effect effect;
    private int quantity;

    public Item(String name, String description, Effect effect, int quantity) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do item não pode ser nulo ou vazio.");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("A quantidade do item deve ser de no mínimo 1.");
        }

        this.name = name;
        this.description = description;
        this.effect = effect;
        this.quantity = quantity;
    }

    public Item(Item other) {
        if (other == null) {
            throw new IllegalArgumentException("O item a ser copiado não pode ser nulo.");
        }

        this.name = other.name;
        this.description = other.description;
        this.effect = other.effect;
        this.quantity = other.quantity;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Effect getEffect() {
        return effect;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("A quantidade não pode ser negativa.");
        }
        this.quantity = quantity;
    }

    @Override
    public int compareTo(Item other) {
        return this.name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return String.format("%s (x%d)", this.name, this.quantity);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Item item = (Item) o;
        return Objects.equals(name, item.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
