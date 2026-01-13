import java.util.Scanner;

public class InventoryManager {
    public static void main(String[] args) {
        String input = "";
        Scanner s = new Scanner(System.in);
        String[] items = new String[1024];
        int[] stock = new int[1024];
        while (!isInputExit(input)){
            printMenu();
            input = s.nextLine();
            doMenuAction(input, s, items, stock);
        }
    }

    private static void doMenuAction(String input, Scanner s, String[] items, int[] stock) {
        if (isInputNew(input)){
            newItem(s, items);
        } else if (isInputBuy(input)) {
            buyItem(s, items, stock);
        } else if (isInputPrint(input)) {
            printInventory (items, stock);
        } else if (isInputSell(input)) {
            sellItems (s, items, stock);
        }
    }

    private static void sellItems(Scanner s, String[] items, int[] stock) {
        System.out.println("Enter name of item");
        String itemName = s.nextLine();
        int indexOfItem = findItem(itemName, items);
        System.out.println("Enter number of items bought");
        int amount = Integer.parseInt(s.nextLine());
        stock [indexOfItem] -= amount;
    }

    private static boolean isInputSell(String input) {
        return "sell".equalsIgnoreCase(input);
    }

    private static void printInventory(String[] items, int[] stock) {
        for (int i = 0; i < items.length; i++){
            if (items[i] == null) {
                return;
            }
            System.out.println(items [i] + " " + stock[i]);
        }
    }

    private static boolean isInputPrint(String input) {
        return "print".equalsIgnoreCase(input);
    }

    private static boolean isInputBuy(String input) {
        return "buy".equalsIgnoreCase(input);
    }

    private static boolean isInputNew(String input) {
        return "new".equalsIgnoreCase(input);
    }

    private static void buyItem(Scanner s, String[] items, int[] stock) {
        System.out.println("Enter name of item");
        String itemName = s.nextLine();
        int indexOfItem = findItem(itemName, items);
        System.out.println("Enter number of items bought");
        int amount = Integer.parseInt(s.nextLine());
        stock [indexOfItem] += amount;
    }

    private static int findItem(String itemName, String[] items) {
        for (int i = 0; i < items.length; i++){
            if (itemName.equals(items[i])){
                return i;
            }
        }
        return -1;
    }

    private static boolean isInputExit(String input) {
        return input.equalsIgnoreCase("exit");
    }

    private static void printMenu() {
        System.out.println("Type 'exit' to exit");
        System.out.println("Type 'new' to add more inventory");
        System.out.println("Type 'buy' to buy items");
        System.out.println("Type 'sell' to sell items");
        System.out.println("Type 'print' to show inventory");
    }

    private static void newItem(Scanner s, String[] items) {
        System.out.println("Enter new item name");
        String newItem = s.nextLine();
        for (int i = 0; i < items.length; i++){
            if (items[i] == null){
                items[i] = newItem;
                return;
            }
        }

    }
}
