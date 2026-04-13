package com.plurasight;

import javax.swing.plaf.IconUIResource;
import java.util.Scanner;

public class SandwichApp {
    public static void main(String[] args) {

            // Creating a scanner
        Scanner theScanner = new Scanner(System.in);

        // ask the user what they prefer
        System.out.println(" What size of Sandwich would you like? ");
        System.out.println( " 1. Regular : $ 5.45");
        System.out.println( " 2. Large: $8.95");

        // store the user selection
        int sandwichSize = theScanner.nextInt();

        double totalPrice = 0;

        if (sandwichSize == 1){
            totalPrice += 5.45;
            System.out.println( "you got number 1");

        } else if ( sandwichSize == 2 ){
            totalPrice += 8.95;
            System.out.println(" you got number 2 ");

        }
        else System.out.println("Wrong choice");

        //Ask the user what size sammy
        System.out.println("Would you like your loaded");
        System.out.println("\tRegular: $1.00 up charge");
        System.out.println("\tLarge: $1.75 up charge");
        theScanner.nextLine();
        double price=0;
        System.out.print("Please say (y/n) ");
        String loaded = theScanner.nextLine();
        if (loaded.equalsIgnoreCase("yes")) {
            if (sandwichSize == 1) {
                price += 1.00;
            } else {
                price += 1.75;
            }
        }
// Asking customer's age
        System.out.println(" How old are you?");
// eating line
        int customerAge =theScanner.nextInt();
         double discount =0;

    // creating if statements  for step 2
        if (customerAge <=17){
            discount = totalPrice * 0.1;
            System.out.println(" You will earn 10% on you order. ");
        } else if (customerAge >= 65) {
            discount = totalPrice * 0.2;
            System.out.println(" You will receive 20% on your order. ");
        }
        // display what will happen if if statements doesn't go through
        else System.out.println(" NO discount");
        // closing  statement
        System.out.println( "Your total price is $" + totalPrice + ".");

    }

}
