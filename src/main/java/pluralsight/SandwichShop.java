package pluralsight;

import java.util.Scanner;

public class SandwichShop {
    public static void main(String[] args) {

        String R = "regular";
        String L = "large";

        double regularPrice = 5.45;
        double largePrice = 8.95;

        int student = 17; // 10% discount
        int seniors = 65; // 20% discount

        Scanner scanner = new Scanner(System.in);

        System.out.print("Regular ;) \n" +
                "Large :) \n" +
                "Choose the size of your sandwich: ");
        String input = scanner.nextLine();
        System.out.println("Are you want it loaded? \n" + " YES or NO \n");
        String loadedTrue = scanner.nextLine();
        System.out.println("Are you a student?: \n" + "YES or NO");
        String studentTrue = scanner.nextLine();
        System.out.println("Are you a senior? 65 or older?  YES or NO ");
        String seniorTrue = scanner.nextLine();

        if (studentTrue.equalsIgnoreCase("YES") && loadedTrue.equalsIgnoreCase("YES")){
            System.out.println("You get 10% discount! ");
            if (input.equalsIgnoreCase(R)) {
                System.out.println("Your price is: $" + ((regularPrice + 1) - (regularPrice / 100) * 10) );
            } else {
                System.out.println("Your base price is: $" + ((largePrice + 1.75) - (largePrice / 100) * 10));
            }
          } else if (seniorTrue.equalsIgnoreCase("YES") && loadedTrue.equalsIgnoreCase("YES")) {
            System.out.println("You get 20% discount!");
            if (input.equalsIgnoreCase(R)) {
                System.out.println("Your price is: $" + ((regularPrice + 1) - (regularPrice / 100) * 20));
            } else {
                System.out.println("Your base price is: $" + ((largePrice + 1.75) - (largePrice / 100) * 20));
            }
        } else if (studentTrue.equalsIgnoreCase("YES")){
            System.out.println("You get 10% discount! ");
            if (input.equalsIgnoreCase(R)) {
                System.out.println("Your price is: $" + (regularPrice - (regularPrice / 100) * 10) );
            } else {
                System.out.println("Your base price is: $" + (largePrice - (largePrice / 100) * 10));
            }
        } else if (seniorTrue.equalsIgnoreCase("YES")) {
            System.out.println("You get 20% discount!");
            if (input.equalsIgnoreCase(R)) {
                System.out.println("Your price is: $" + (regularPrice - (regularPrice / 100) * 20 ));
            } else {
                System.out.println("Your base price is: $" + (largePrice - (largePrice / 100) * 20));
            }
        }else{
            if (input.equalsIgnoreCase(R)) {
                System.out.println("Your base price is: " + regularPrice);
            } else {
                System.out.println("Your base price is: " + largePrice);
            }
        }


    }
}
