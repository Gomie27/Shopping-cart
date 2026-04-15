import java.util.Scanner;

public class Main{
    public static void main(String[] args){

        //shopping cart program
        Scanner scanner = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        char currency = 'R';
        double total;


        System.out.print("What item would you like to buy?: ");
        item = scanner.nextLine();

        System.out.print("What is the price for each: ");
        price = Double.parseDouble(scanner.nextLine());

        System.out.print("How many would you like: ");
        quantity = Integer.parseInt(scanner.nextLine());

        total = price*quantity;

        System.out.println("\nYou have bought " + quantity + " " + item + "/s");
        System.out.println("your total is " + currency + total);


        scanner.close();
    }
}
