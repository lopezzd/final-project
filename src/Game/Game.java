package Game;

import Domain.Character.Archer;
import Domain.Character.Character;
import Domain.Character.Warrior;
import Domain.Character.Wizard;
import Domain.Enemy.Dragon;
import Domain.Enemy.Goblin;
import Domain.Enemy.Orc;
import Domain.Item.Effect;
import Domain.Item.Item;
import Utils.Dice;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;


public class Game {
    private Character player;
    private final Scanner scanner;
    private int battlesFought = 0;

    public Game() {
        this.scanner = new Scanner(System.in);
    }


    public void start() {
        try {
            System.out.println("BEM-VINDO À AVENTURA!");
            System.out.println("=====================");

            createCharacter();
            mainLoop();

            System.out.println("=====================");
            System.out.println("FIM DE JOGO.");

        } catch (Exception e) {
            System.err.println("Ocorreu um erro inesperado que forçou o encerramento do jogo.");
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }

    private void createCharacter() {
        String name = promptForName();
        int classChoice = promptForClass();

        switch (classChoice) {
            case 1:
                player = new Warrior(name, 100, 15, 10, 1);
                break;
            case 2:
                player = new Archer(name, 80, 20, 5, 1);
                break;
            case 3:
                player = new Wizard(name, 70, 25, 3, 1);
                break;
        }

        // Adiciona itens iniciais
        player.getInventory().addItem(new Item("Poção de Vida", "Restaura 25 de vida.", Effect.HEAL, 3));
        player.getInventory()
                .addItem(new Item("Elixir de Força", "Aumenta o ataque por 3 turnos.", Effect.ATTACK_BUFF, 1));

        System.out.printf("%nPersonagem criado: %s, o %s!%n", player.getName(), player.getClass().getSimpleName());
    }

    private void mainLoop() {
        while (player.isAlive()) {
            printMainMenu();
            int choice = readIntInput();

            switch (choice) {
                case 1:
                    explore();
                    break;
                case 2:
                    showStatus();
                    break;
                case 3:
                    openInventory();
                    break;
                case 4:
                    System.out.println("Você decidiu descansar e sair da aventura por enquanto. Até a próxima!");
                    return;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }
        }
        System.out.printf("%n%s foi derrotado. A aventura termina aqui...%n", player.getName());
    }

    private void explore() {
        System.out.println("\nVocê se aventura por terras desconhecidas...");
        int roll = Dice.roll(10);

        if (roll <= 6) { // 60% de chance de encontrar um inimigo
            System.out.println("Um inimigo aparece!");
            battlesFought++;
            Character enemy = selectEnemy();
            fight(enemy);
        } else if (roll <= 9) { // 30% de chance de encontrar um item
            System.out.println("Você encontrou um item!");
            Item foundItem = new Item("Poção de Vida", "Restaura 25 de vida.", Effect.HEAL, 1);
            player.getInventory().addItem(foundItem);
            System.out.printf("Você guardou: %s%n", foundItem.getName());
        } else { // 10% de chance de não encontrar nada
            System.out.println("A área parece calma. Você não encontrou nada de interessante.");
        }
    }

    private Character selectEnemy() {
        if (battlesFought > 5 && Dice.roll(10) > 7) {
            System.out.println("Um poderoso Dragão surge das sombras!");
            return new Dragon();
        } else if (battlesFought > 2 && Dice.roll(10) > 5) {
            System.out.println("Um Orc robusto bloqueia seu caminho!");
            return new Orc();
        } else {
            System.out.println("Um Goblin sorrateiro salta para o ataque!");
            return new Goblin();
        }
    }

    private void fight(Character enemy) {
        System.out.printf("%n--- INÍCIO DO COMBATE: %s vs %s ---%n", player.getName(), enemy.getName());

        while (player.isAlive() && enemy.isAlive()) {
            System.out.println("\n--- SEU TURNO ---");
            showCombatStatus(enemy);
            printCombatMenu();

            int choice = readIntInput();
            if (choice == 1) {
                player.attack(enemy);
            } else if (choice == 2) {
                openInventory();
            } else {
                System.out.println("Ação inválida, você perdeu seu turno!");
            }

            player.endTurn(); // Processa o fim do turno para buffs

            if (enemy.isAlive()) {
                System.out.println("\n--- TURNO DO INIMIGO ---");
                enemy.attack(player);
                enemy.endTurn();
            }
        }

        if (player.isAlive()) {
            System.out.printf("%n--- FIM DO COMBATE: Você derrotou %s! ---%n", enemy.getName());
            // Lógica de recompensa (XP, itens, etc.) pode ser adicionada aqui
        }
    }

    private void openInventory() {
        System.out.println("\n--- INVENTÁRIO ---");
        List<Item> items = player.getInventory().getSortedItems();
        if (items.isEmpty()) {
            System.out.println("Seu inventário está vazio.");
            return;
        }

        for (int i = 0; i < items.size(); i++) {
            System.out.printf("%d. %s - %s%n", i + 1, items.get(i), items.get(i).getDescription());
        }
        System.out.println("0. Voltar");
        System.out.print("Escolha um item para usar: ");

        int choice = readIntInput();
        if (choice > 0 && choice <= items.size()) {
            Item selectedItem = items.get(choice - 1);
            player.useItem(selectedItem);
            player.getInventory().removeItem(selectedItem.getName(), 1);
        }
    }

    private void showStatus() {
        System.out.println("\n--- STATUS DO PERSONAGEM ---");
        System.out.printf("Nome: %s (%s)%n", player.getName(), player.getClass().getSimpleName());
        System.out.printf("Nível: %d%n", player.getLevel());
        System.out.printf("Vida: %d / %d%n", player.getHealth(), player.getMaxHealth());

        if (player instanceof Wizard) {
            System.out.printf("Mana: %d / %d%n", ((Wizard) player).getMana(), ((Wizard) player).getMaxMana());
        }

        System.out.printf("Ataque: %d%n", player.getDamage());
        System.out.printf("Defesa: %d%n", player.getDefense());
        System.out.println("--------------------------");
    }

    private void showCombatStatus(Character enemy) {
        System.out.printf("Sua Vida: %d/%d | Vida do %s: %d/%d%n",
                player.getHealth(), player.getMaxHealth(),
                enemy.getName(), enemy.getHealth(), enemy.getMaxHealth());
    }

    private String promptForName() {
        String name;
        while (true) {
            System.out.print("Digite o nome do seu herói: ");
            name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                break;
            }
            System.out.println("O nome não pode ser vazio.");
        }
        return name;
    }


    private int promptForClass() {
        System.out.println("\nEscolha sua classe:");
        System.out.println("1. Guerreiro - Forte e resistente.");
        System.out.println("2. Arqueiro - Ágil e preciso, com chance de acerto crítico.");
        System.out.println("3. Mago - Poderoso, mas dependente de mana.");

        int choice;
        while (true) {
            System.out.print("Opção: ");
            choice = readIntInput();
            if (choice >= 1 && choice <= 3) {
                break;
            }
            System.out.println("Classe inválida. Escolha entre 1 e 3.");
        }
        return choice;
    }

    private void printMainMenu() {
        System.out.println("\nO que você deseja fazer?");
        System.out.println("1. Explorar");
        System.out.println("2. Ver status");
        System.out.println("3. Abrir inventário");
        System.out.println("4. Sair do jogo");
        System.out.print("Opção: ");
    }

    private void printCombatMenu() {
        System.out.println("Escolha sua ação:");
        System.out.println("1. Atacar");
        System.out.println("2. Usar item");
        System.out.print("Opção: ");
    }

    private int readIntInput() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, digite um número.");
            scanner.next();
            return -1;
        } finally {
            scanner.nextLine();
        }
    }
}
