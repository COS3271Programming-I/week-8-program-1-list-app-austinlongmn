import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Main {

  public static void main(String[] args) {
    List<String> items = new ArrayList<>();

    // Main program loop
    try (Scanner scanner = new Scanner(System.in)) {
      while (true) {
        clearScreen();
        System.out.println("Current List:");
        displayCurrentList(items);

        System.out.println("What would you like to do?");
        System.out.println(
          "Options: A: Add item, E: edit item, I: insert item, D: delete item, Q: quit"
        );
        System.out.print("Your choice > ");

        String choice = scanner.nextLine();

        if (choice.matches("^\\s*[Aa](dd item)?")) {
          addItem(items, scanner);
        } else if (choice.matches("^\\s*[Qq](uit)?")) {
          break;
        } else {
          // The user cannot do the following operations if the list is empty
          if (items.size() == 0) {
            System.out.print(
              "The list is empty. Please make another choice. <Press enter to continue>"
            );
            scanner.nextLine();
            continue;
          }
          if (choice.matches("^\\s*[Ee](dit item)?")) {
            editItem(items, scanner);
          } else if (choice.matches("^\\s*[Ii](nsert item)?")) {
            insertItem(items, scanner);
          } else if (choice.matches("^\\s*[Dd](elete item)?")) {
            deleteItem(items, scanner);
          }
        }
      }
    }
  }

  /// Prompts for a 1-based index, returns -1 if the user cancelled.
  public static int promptForIndex(Scanner scanner, List<String> list) {
    int idx;
    while (true) {
      System.out.print("Enter the index of the item or Q to cancel: ");
      try {
        String result = scanner.nextLine();

        if (result.matches("^\\s*[Qq](uit)?")) {
          return -1;
        } else {
          idx = Integer.parseInt(result);
        }

        if (idx > 0 && idx <= list.size()) {
          return idx - 1;
        } else {
          System.out.println("That item doesn't exist.");
        }
      } catch (NumberFormatException e) {
        System.out.println("Enter a valid number.");
      }
    }
  }

  public static String promptForItem(Scanner scanner) {
    System.out.print("Enter the item: ");
    return scanner.nextLine();
  }

  public static boolean addItem(List<String> list, Scanner scanner) {
    return list.add(promptForItem(scanner));
  }

  public static void editItem(List<String> list, Scanner scanner) {
    int idx = promptForIndex(scanner, list);
    if (idx == -1) {
      return;
    }

    list.set(idx, promptForItem(scanner));
  }

  public static void insertItem(List<String> list, Scanner scanner) {
    int idx = promptForIndex(scanner, list);
    if (idx == -1) {
      return;
    }

    list.add(idx, promptForItem(scanner));
  }

  public static void deleteItem(List<String> list, Scanner scanner) {
    System.out.print("Are you sure? (Y/N): ");
    if (scanner.nextLine().matches("^\\s*\\s*[Yy](es)?")) {
      int idx = promptForIndex(scanner, list);
      if (idx == -1) {
        return;
      }

      list.remove(idx);
    } else {
      System.out.println("Operation cancelled.");
    }
  }

  /// Displays list in a nicely tabulated format
  public static void displayCurrentList(List<String> list) {
    int listSize = list.size();

    // Determine how wide the columns should be
    int indexColumnWidth = ((Integer) listSize).toString().length();

    int itemColumnWidth = 0;
    for (String item : list) {
      int itemLength = item.length();
      if (itemLength > itemColumnWidth) {
        itemColumnWidth = itemLength;
      }
    }

    String indexColumnLabel = "INDEX";

    int indexColumnLabelWidth = indexColumnLabel.length();
    if (indexColumnLabelWidth > indexColumnWidth) {
      indexColumnWidth = indexColumnLabelWidth;
    }

    String itemColumnLabel = "ITEM";

    int itemColumnLabelWidth = itemColumnLabel.length();
    if (itemColumnLabelWidth > itemColumnWidth) {
      itemColumnWidth = itemColumnLabelWidth;
    }

    // Print table headers
    System.out.format(
      "%-" + indexColumnWidth + "s %" + itemColumnWidth + "s\n",
      "INDEX",
      "ITEM"
    );

    // Print placeholder if the list is empty
    if (listSize == 0) {
      System.out.println("<EMPTY>");
    }

    // Display items
    for (int i = 0; i < listSize; i++) {
      System.out.format(
        "%-" + indexColumnWidth + "d %" + itemColumnWidth + "s\n",
        i + 1, // 1-based index
        list.get(i)
      );
    }

    System.out.println();
  }

  // https://stackoverflow.com/questions/2979383/how-to-clear-the-console-using-java
  public static void clearScreen() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
  }
}
