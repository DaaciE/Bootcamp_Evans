package com.bobashop.ui;

import com.bobashop.enums.RefresherType;
import com.bobashop.enums.Size;
import com.bobashop.enums.SnackType;
import com.bobashop.enums.TeaBase;
import com.bobashop.models.Order;
import com.bobashop.models.Product;
import com.bobashop.models.Refresher;
import com.bobashop.models.Snack;
import com.bobashop.persistence.ReceiptManager;

import java.time.format.DateTimeFormatter;
import java.util.List;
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
            System.out.println("[1] At Your Service ");
            System.out.println("[0] Off Duty");
            System.out.println();

            System.out.println("Well, What's Tea?");
            userInput = scanner.nextLine();

            switch (userInput){
                case "1":
                    System.out.println("You're in for a treat...\n");
                    System.out.println("Who do we have the pleasure of serving?");
                    userInput = scanner.nextLine();

                    String customerName = userInput;

                    System.out.println("Well " + customerName + ", let's chat!\n");

                    currentOrder = new Order(customerName);

                    displayOrderScreen();
                    break;

                case "0":
                    System.out.println("Smooches!");
                    return;

                default:
                    System.out.println("Bold choice. Invalid, but bold. Try again.\n");
                    break;
            }
        }
    }

    private void
    displayOrderScreen(){
        String userInput = "";

        while (true) {
            System.out.println("    AT YOUR SERVICE");
            System.out.println("What are we sipping today?");
            System.out.println();
            System.out.println("[1] The Usual? Never");
            System.out.println("[2] The Main Characters");
            System.out.println("[3] A Little Refresher");
            System.out.println("[4] A Little Bite");
            System.out.println("[5] So, Here's the Tea!");
            System.out.println("[6] Scratch That!");
            System.out.println("[7] Check, Please!");
            System.out.println("[0] Service Cancelled");
            System.out.println();

            System.out.println("And you want...");
            userInput = scanner.nextLine();

            switch (userInput){
                case "1":
                    System.out.println(promptForSize());
                    System.out.println(promptForTeaBase());
                    break;

                case  "2":
                    break;

                case "3":
                    addRefresher();
                    System.out.println("TEST: " + currentOrder.getProducts().size());
                    System.out.println("TEST TOTAL: $" + currentOrder.getTotal());
                    break;

                case "4":
                    addSnack();
                    System.out.println("TEST: " + currentOrder.getProducts().size());
                    System.out.println("TEST TOTAL: $" + currentOrder.getTotal());
                    break;

                case "5":
                    displayOrder();
                    break;

                case "6":
                    break;

                case "7":
                    break;

                case "0":
                    currentOrder = null;
                    System.out.println("A change of heart? How scandalous!\n");
                    return;

                default:
                    System.out.println("Bold choice. Invalid, but bold. Try again.\n");
                    break;


            }
        }
    }



    private void buildCustomBoba(){}
    private void selectSignatureBoba(){}

    private void displayOrder(){
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("h:mm a");

        System.out.println("           SO, HERE'S THE TEA!");
        System.out.println("Let's see what you've gotten yourself into\n");
        if(currentOrder.isEmpty()){
            System.out.println("No tea to spill just yet. Your order is empty!\n");
        }else{
            System.out.println("Customer: " + currentOrder.getCustomerName());
            System.out.println("Date: " + currentOrder.getDateTime().format(dateFormatter));
            System.out.println("Time: " + currentOrder.getDateTime().format(timeFormatter));
            System.out.println("=".repeat(50) + "\n");

            List<Product> products = currentOrder.getProducts();
            for(int i = 0; i < products.size(); i++){
                System.out.printf("[%d] %-30s%10s%n\n",
                        (i + 1),
                        products.get(i).getName(),
                        "$" + products.get(i).getPrice());

                String details = products.get(i).getDetails();
                int nameLength = products.get(i).getName().length();
                details = details.substring(nameLength);

                details = details.strip();

                if (!details.isEmpty()){
                    System.out.println(details);
                }
            }
        }
    }

    private void addRefresher(){
        RefresherType[] refresherTypes = RefresherType.values();

        System.out.println("      A LITTLE REFRESHER");
        System.out.println("A little refresh wouldn't hurt\n");

        for (int i = 0; i < refresherTypes.length; i++) {
            System.out.println("[" + (i + 1) + "] " +
                    refresherTypes[i].getDisplayName());
        }

        System.out.println("\n      THE SIPPING RATES");

        for (Size size : Size.values()) {
            Refresher menuRefresher = new Refresher(refresherTypes[0], size);

            System.out.printf("%-10s (%doz)  $%s%n",
                    size,
                    size.getOunces(),
                    menuRefresher.getPrice());
        }

        System.out.println("What's refreshing you today?");

        int refresherInput = promptForChoice(refresherTypes.length);

        RefresherType selectedRefresher = refresherTypes[refresherInput - 1];

        Refresher refresher = new Refresher(selectedRefresher, promptForSize());

        currentOrder.addProduct(refresher);
        System.out.println("\n" + refresher.getName() + "? Impeccable taste, as expected. Consider it added!\n");
    }
    private void addSnack(){
        SnackType[] snackTypes = SnackType.values();

        System.out.println("      A LITTLE BITE");
        System.out.println("Because sipping isn't enough\n");

        for (int i = 0; i < snackTypes.length; i++) {
            Snack menuSnack = new Snack(snackTypes[i]);

            System.out.printf("[%d] %-25s $%s%n",
                    (i + 1),
                    snackTypes[i].getDisplayName(),
                    menuSnack.getPrice());
        }
        System.out.println("What are we nibbling on?");

        int snackInput = promptForChoice(snackTypes.length);

        SnackType selectedSnack = snackTypes[snackInput - 1];

        Snack snack = new Snack(selectedSnack);

         currentOrder.addProduct(snack);
        System.out.println("\n" + snack.getName() + "? A little indulgence never hurt. Consider it added!\n");
    }

    private void checkout(){}

    private Size promptForSize(){
        //dynamic menu, so I can add if I add anything, I don't
        //have to change anything here.
        Size[] sizes = Size.values();

            for (int i = 0; i < sizes.length; i++) {
                System.out.println("[" + (i + 1) + "] " + sizes[i] +
                        " (" + sizes[i].getOunces() + "oz)");
            }
            System.out.println("How thirsty are we, really?");

            int sizeInput=promptForChoice(sizes.length);

            return sizes[sizeInput - 1];
    }

    private TeaBase promptForTeaBase(){
        TeaBase[] teaBases = TeaBase.values();

            System.out.println("What's your Type?");
            for (int i = 0; i < teaBases.length; i++) {
                System.out.println("[" + (i + 1) + "] " + teaBases[i]);
            }
            System.out.println("Don't keep us on the edge of our seats!");

            int teaBasesInput = promptForChoice(teaBases.length);

            return teaBases[teaBasesInput - 1];
    }

    private int promptForChoice(int maxChoice){
        int choiceInput = 0;

        while (true) {
            try {
                choiceInput = Integer.parseInt(scanner.nextLine());

                if (choiceInput >= 1 && choiceInput <= maxChoice) {
                    return choiceInput;
                }else {
                    System.out.println("Bold choice. Invalid, but bold. Try again.\n");
                }
            }catch (NumberFormatException ex){
                System.out.println("Numbers, darling. We're not writing a novel.\n");
            }
        }
    }


}
