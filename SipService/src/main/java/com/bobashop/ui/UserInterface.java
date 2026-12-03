package com.bobashop.ui;

import com.bobashop.enums.Size;
import com.bobashop.enums.TeaBase;
import com.bobashop.models.Order;
import com.bobashop.persistence.ReceiptManager;

import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private Order currentOrder;
    private ReceiptManager receiptManager;

    public UserInterface() {
        scanner = new Scanner(System.in);
        receiptManager = new ReceiptManager();
    }

    public void displayHomeScreen(){



        String userInput = "";

        while (true){
            System.out.println("      S I P S E R V I C E");
            System.out.println("At your service, one sip at a time");
            System.out.println("");
            System.out.println("Oh, you have taste. This way!");
            System.out.println("[1] ");
            System.out.println("[0] Not Today");
            System.out.println();

            System.out.println("Well, What's Tea?");
            userInput = scanner.nextLine();

            switch (userInput){
                case "1":
                    System.out.println("So it started with this...\n");

                    break;

                case "0":
                    System.out.println("Smooches!");
                    return;

                default:
                    System.out.println("You gave an invalid choice. Try again\n");
                    break;
            }
        }


    }
    private void displayOrderMenu(){}
    private void buildCustomBoba(){}
    private void selectSignatureBoba(){}
    private void addRefresher(){}
    private void addSnack(){}
    private void checkout(){}
    private Size promptForSize(){
        return null;
    }
    private TeaBase promptForTeaBase(){
        return null;
    }
    private int promptForChoice(){
        return 0;
    }


}
