package Domain.Inventory;

import Domain.Item.Item;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Inventory {
    private final Map<String, Item> items;
    private final int capacity;

    public Inventory(int capacity) {
        this.capacity = capacity;
        this.items = new HashMap<>();
    }

    public Inventory(Inventory other) {
        this.capacity = other.capacity;
        this.items = new HashMap<>();
        for (Item item : other.items.values()) {
            this.items.put(item.getName(), new Item(item));
        }
    }

    public boolean addItem(Item itemToAdd) {
        Item existingItem = items.get(itemToAdd.getName());

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + itemToAdd.getQuantity());
            return true;
        }

        if (items.size() < capacity) {
            items.put(itemToAdd.getName(), new Item(itemToAdd));
            return true;
        }

        System.out.println("Inventário cheio! Não é possível adicionar: " + itemToAdd.getName());
        return false;
    }

    public boolean removeItem(String itemName, int quantity) {
        Item item = items.get(itemName);

        if (item == null || item.getQuantity() < quantity) {
            return false;
        }

        item.setQuantity(item.getQuantity() - quantity);

        if (item.getQuantity() <= 0) {
            items.remove(itemName);
        }

        return true;
    }

    public Optional<Item> getItem(String name) {
        return Optional.ofNullable(items.get(name));
    }

    public List<Item> getSortedItems() {
        List<Item> sortedList = new ArrayList<>(items.values());
        Collections.sort(sortedList);
        return sortedList;
    }

    public void listItems() {
        if (items.isEmpty()) {
            System.out.println("Inventário vazio.");
            return;
        }

        System.out.println("--- Itens no Inventário ---");
        for (Item item : getSortedItems()) {
            System.out.println("- " + item); // Usa o toString() do Item
        }
        System.out.println("---------------------------");
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCurrentSize() {
        return items.size();
    }

    public boolean isFull() {
        return items.size() >= capacity;
    }
}

