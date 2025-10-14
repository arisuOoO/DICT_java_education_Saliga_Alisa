package CoffeeMachine;

public class CoffeeMachine {

    // Запаси кавомашини
    private int water = 400;
    private int milk = 540;
    private int coffeeBeans = 120;
    private int disposableCups = 9;
    private int money = 550;

    // Поточний стан кавомашини
    private State state = State.ACTION;

    // Тимчасові змінні для заповнення
    private int fillStep = 0;

    private enum State {
        ACTION,       // Очікуємо вибір дії
        BUY,          // Очікуємо вибір типу кави
        FILL          // Очікуємо введення кількостей для поповнення
    }

    public void processInput(String input) {
        switch (state) {
            case ACTION:
                handleAction(input);
                break;
            case BUY:
                handleBuy(input);
                break;
            case FILL:
                handleFill(input);
                break;
        }
    }

    private void handleAction(String input) {
        switch (input) {
            case "buy":
                System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back – to main menu:");
                state = State.BUY;
                break;
            case "fill":
                System.out.println("Write how many ml of water do you want to add:");
                fillStep = 1;
                state = State.FILL;
                break;
            case "take":
                System.out.println("I gave you " + money);
                money = 0;
                break;
            case "remaining":
                printState();
                break;
            case "exit":
                // Нічого не робимо, головна програма завершить цикл
                break;
            default:
                System.out.println("Unknown action");
        }
    }

    private void handleBuy(String input) {
        if (input.equals("back")) {
            state = State.ACTION;
            return;
        }

        int neededWater = 0;
        int neededMilk = 0;
        int neededCoffee = 0;
        int cost = 0;

        switch (input) {
            case "1": // espresso
                neededWater = 250;
                neededCoffee = 16;
                cost = 4;
                break;
            case "2": // latte
                neededWater = 350;
                neededMilk = 75;
                neededCoffee = 20;
                cost = 7;
                break;
            case "3": // cappuccino
                neededWater = 200;
                neededMilk = 100;
                neededCoffee = 12;
                cost = 6;
                break;
            default:
                System.out.println("Invalid choice");
                state = State.ACTION;
                return;
        }

        // Перевірка ресурсів
        if (water < neededWater) {
            System.out.println("Sorry, not enough water!");
        } else if (milk < neededMilk) {
            System.out.println("Sorry, not enough milk!");
        } else if (coffeeBeans < neededCoffee) {
            System.out.println("Sorry, not enough coffee beans!");
        } else if (disposableCups < 1) {
            System.out.println("Sorry, not enough disposable cups!");
        } else {
            System.out.println("I have enough resources, making you a coffee!");
            water -= neededWater;
            milk -= neededMilk;
            coffeeBeans -= neededCoffee;
            disposableCups -= 1;
            money += cost;
        }

        state = State.ACTION;
    }

    private void handleFill(String input) {
        int amount = Integer.parseInt(input);
        switch (fillStep) {
            case 1:
                water += amount;
                System.out.println("Write how many ml of milk do you want to add:");
                fillStep = 2;
                break;
            case 2:
                milk += amount;
                System.out.println("Write how many grams of coffee beans do you want to add:");
                fillStep = 3;
                break;
            case 3:
                coffeeBeans += amount;
                System.out.println("Write how many disposable cups of coffee do you want to add:");
                fillStep = 4;
                break;
            case 4:
                disposableCups += amount;
                state = State.ACTION;
                break;
        }
    }

    private void printState() {
        System.out.println("The coffee machine has:");
        System.out.println(water + " of water");
        System.out.println(milk + " of milk");
        System.out.println(coffeeBeans + " of coffee beans");
        System.out.println(disposableCups + " of disposable cups");
        System.out.println(money + " of money");
    }
}
