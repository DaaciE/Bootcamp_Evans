package com.bobashop.ui;

import com.bobashop.enums.*;
import com.bobashop.models.*;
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

    private void displayOrderScreen(){
        String userInput = "";

        while (true) {
            System.out.println("\n    AT YOUR SERVICE");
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
                    selectSignatureBoba();
                    break;

                case "3":
                    addRefresher();
                    break;

                case "4":
                    addSnack();
                    break;

                case "5":
                    displayOrder();
                    break;

                case "6":
                    System.out.println("               SCRATCH THAT!");
                    System.out.println("A change of heart? You haven't even committed.\n");
                    System.out.println("-".repeat(50) + "\n");

                    if (!currentOrder.isEmpty()){
                        displayOrder();

                        System.out.println("Which item are you writing off?");
                        int itemRemoval = promptForChoice(currentOrder.getProducts().size());

                        currentOrder.removeProduct(itemRemoval - 1);
                        System.out.println("Just like that, it's history!");
                    } else {
                        System.out.println("Not a sip, not a bite. How tragic.\n");
                    }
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

    private void selectSignatureBoba(){
        SignatureRecipe[] signatureRecipes = SignatureRecipe.values();

        System.out.println("               THE MAIN CHARACTER!");
        System.out.println("           We spilled that rumor");
        System.out.println("-".repeat(50) + "\n");

        for (int i = 0; i < signatureRecipes.length; i++) {
            System.out.println("[" + (i + 1) + "] " +
                    signatureRecipes[i].getDisplayName());
        }

        System.out.println("\n      THE SIPPING RATES");

        for (Size size : Size.values()) {
            SignatureBoba menuSignature = new SignatureBoba(signatureRecipes[0], size);

            System.out.printf("%-10s (%doz)  $%s%n",
                    size,
                    size.getOunces(),
                    menuSignature.getPrice());
        }
        System.out.println("Who's stealing the spotlight today?");

        int signatureInput = promptForChoice(signatureRecipes.length);

        SignatureRecipe selectedSignature = signatureRecipes[signatureInput - 1];

        SignatureBoba signatureBoba = new SignatureBoba(selectedSignature, promptForSize());

    while (true){
        while (true) {
            System.out.println("       A LITTLE PERSONAL TOUCH");
            System.out.println("        Particular, aren't we?\n");

            System.out.println("[1] Add a topping");
            System.out.println("[2] Remove a topping");
            System.out.println("[3] Make it extra");
            System.out.println("[4] She's perfect. Add to order!");

            System.out.println("\nHow particular are we feeling today?");

            int customizationInput = promptForChoice(4);

            switch (customizationInput) {
                case 1:
                    ToppingType[] toppingTypes = ToppingType.values();

                    System.out.println("\n      THE FINISHING TOUCH");
                    System.out.println("Being extra is encouraged here.\n");

                    for (int i = 0; i < toppingTypes.length; i++) {
                        System.out.println("[" + (i + 1) + "] " + toppingTypes[i]);
                    }

                    System.out.println("\nWhat are we adding?");
                    int toppingInput = promptForChoice(toppingTypes.length);

                    ToppingType selectedTopping = toppingTypes[toppingInput - 1];

                    signatureBoba.addTopping(selectedTopping);

                    System.out.println("\nA little more personality. Consider it added!\n");
                    break;

                case 2:
                    List<Topping> removalToppings = signatureBoba.getToppings();

                    System.out.println("\n      LESS IS MORE");
                    System.out.println("A change of heart? We understand.\n");

                    if (removalToppings.isEmpty()) {
                        System.out.println("Nothing to write off. You're in the clear!\n");
                        break;
                    }

                    for (int i = 0; i < removalToppings.size(); i++) {
                        System.out.println("[" + (i + 1) + "] " +
                                removalToppings.get(i).getToppingType());
                    }

                    System.out.println("\nWhat's getting the boot?");
                    int removalInput = promptForChoice(removalToppings.size());

                    ToppingType selectedRemoval = removalToppings.get(removalInput - 1).getToppingType();

                    signatureBoba.removeTopping(selectedRemoval);

                    System.out.println("\nJust like that, it's history!\n");
                    break;

                case 3:
                    List<Topping> extraToppings = signatureBoba.getToppings();

                    System.out.println("\n      A LITTLE EXTRA");
                    System.out.println("Extra? Naturally.\n");

                    if (extraToppings.isEmpty()) {
                        System.out.println("Extra of nothing? That's a first!\n");
                        break;
                    }

                    for (int i = 0; i < extraToppings.size(); i++) {
                        System.out.println("[" + (i + 1) + "] " +
                                extraToppings.get(i).getToppingType() +
                                (extraToppings.get(i).isExtra() ? " (Extra)" : ""));
                    }

                    System.out.println("\nWhat can't you get enough of?");
                    int extraInput = promptForChoice(extraToppings.size());

                    Topping selectedExtra = extraToppings.get(extraInput - 1);

                    if (selectedExtra.isExtra()) {
                        System.out.println("\nAlready extra. How much more dramatic can we get?\n");
                    } else {
                        signatureBoba.requestExtra(selectedExtra.getToppingType());
                        System.out.println("\nA little excessive, but we respect it!\n");
                    }
                    break;

                case 4:
                    currentOrder.addProduct(signatureBoba);
                    System.out.println("\n" + signatureBoba.getName() +
                            "? A star in the making. Consider it added!\n");
                    return;
            }
        }

    }


    }

    private void displayOrder(){
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("h:mm a");

        System.out.println("           SO, HERE'S THE TEA!");
        System.out.println("Let's see what you've gotten yourself into\n");
        System.out.println("-".repeat(50) + "\n");

        if(currentOrder.isEmpty()){
            System.out.println("No tea to spill just yet. Your order is empty!\n");
        }else{
            System.out.println("Customer: " + currentOrder.getCustomerName());
            System.out.println("Date: " + currentOrder.getDateTime().format(dateFormatter));
            System.out.println("Time: " + currentOrder.getDateTime().format(timeFormatter));
            System.out.println("-".repeat(50) + "\n");

            List<Product> products = currentOrder.getProducts();
            for(int i = 0; i < products.size(); i++){
                System.out.printf("[%d] %-30s%10s%n",
                        (i + 1),
                        products.get(i).getName(),
                        "$" + products.get(i).getPrice());

                String details = products.get(i).getDetails();
                int nameLength = products.get(i).getName().length();
                details = details.substring(nameLength);

                details = details.strip();

                if (!details.isEmpty()){
                    System.out.println(details);
                    System.out.println("");
                }
        }
            System.out.println("-".repeat(50) + "\n");
            System.out.printf("%-34s%10s%n", "THE DAMAGE:", "$" + currentOrder.getTotal());
        }
    }

    private void addRefresher(){
        RefresherType[] refresherTypes = RefresherType.values();

        System.out.println("      A LITTLE REFRESHER");
        System.out.println("A little refresh wouldn't hurt\n");
        System.out.println("-".repeat(50) + "\n");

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
        System.out.println("-".repeat(50) + "\n");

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
