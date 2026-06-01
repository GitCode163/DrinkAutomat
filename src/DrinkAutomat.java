import java.util.Scanner;

public class DrinkAutomat {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String[] drinks = {"Cola", "Spezi", "Water"};
        int choice;

        do{
            System.out.println("\n ---Drink Machine---");
            System.out.println("1.Show drinks");
            System.out.println("2.Choose a drink");
            System.out.println("3.Exit");

            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    System.out.println("Available drinks");
                    for (int i = 0; i < drinks.length; i++){
                        System.out.println((i + 1) + "." + drinks[i]);
                    }
                    break;

                case 2:
                    System.out.println("Enter the drink number :");
                    int number = sc.nextInt();

                    if (number >= 1 && number <= drinks.length) {
                        System.out.println("You chose " + drinks[number - 1] + ".");
                    } else {
                        System.out.println("Invalid choice!");
                    }
                    break;

                case 3:
                    System.out.println("Program closed!");
                    break;
            }
        } while (choice != 3);

        sc.close();
    }
}
