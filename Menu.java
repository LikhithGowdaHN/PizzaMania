import java.util.Scanner;

public class Menu {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int choice;

        System.out.println("Menu:");
        System.out.println("1. Veg Pizza.");
        System.out.println("2. Non-Veg Pizza.");
        System.out.println("3. Delux Veg Pizza.");
        System.out.println("4. Delux Non-Veg Pizza.");
        System.out.println("5. Exit.");

        System.out.println("Enter your choice");

        choice=s.nextInt();

        switch (choice){
            case 1:
            System.out.println("Veg Pizza");
            System.out.println("1.With Extra Cheese.");
            System.out.println("2.With Extra Toppings.");

            System.out.println("Enter your choice:");
            int Choice1=s.nextInt();
            switch (Choice1){
                case 1:
                System.out.println("Extra Cheese Veg Pizza");
                break;
                case 2:
                System.out.println("Extra Toppings Veg Pizza");
                break;
                default:
                System.out.println("Invalid choice");
            }
            break;

            case 2:
            System.out.println("Non-Veg Pizza");
            System.out.println("1.With Extra Cheese.");
            System.out.println("2.With Extra Toppings.");

            System.out.println("Enter your choice:");
            int choice2=s.nextInt();

            switch (choice2){
                case 1:
                System.out.println("Extra Cheese Non-Veg Pizza");
                break;
                case 2:
                System.out.println("Extra Toppings Non-Veg Pizza");
                break;
                default:
                System.out.println("Invalid choice");
            }
        }
  
    }
}