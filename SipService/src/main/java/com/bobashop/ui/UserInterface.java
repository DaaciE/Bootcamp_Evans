/*package com.bobashop.ui;

import com.bobashop.enums.*;
import com.bobashop.models.*;
import com.bobashop.persistence.ReceiptManager;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



public class UserInterface {
    private Scanner scanner;
    private Order currentOrder;
    private ReceiptManager receiptManager;


    private static final String LAVENDER = "\u001B[38;2;216;197;242m";
    private static final String BLUSH = "\u001B[38;2;242;213;223m";
    private static final String MATCHA = "\u001B[38;2;188;225;204m";
    private static final String MILK_TEA = "\u001B[38;2;244;216;181m";
    private static final String CREAM = "\u001B[38;2;246;240;232m";
    private static final String ROSE = "\u001B[38;2;232;150;150m";

    private static final String BOLD = "\u001B[1m";
    private static final String ITALIC = "\u001B[3m";
    private static final String RESET = "\u001B[0m";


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
                    buildCustomBoba();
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
                    checkout();

                    if (currentOrder == null) {
                        return;
                    }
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

    private void buildCustomBoba(){

            System.out.println("             THE USUAL? NEVER");
            System.out.println("          Particular, aren't we?\n");
            System.out.println("-".repeat(50) + "\n");

            // Display base prices
            System.out.println("         THE SIPPING RATES");
            System.out.println("SMALL  (16oz)  $4.50");
            System.out.println("MEDIUM (20oz)  $5.50");
            System.out.println("LARGE  (24oz)  $6.50");
            System.out.println("Premium and extra toppings cost more.\n");

            // Size
            Size selectedSize = promptForSize();

            // Tea base
            TeaBase selectedTeaBase = promptForTeaBase();

            // Temperature
            Temperature[] temperatures = Temperature.values();

            System.out.println("\nWhat's the temperature of the situation?");

            for (int i = 0; i < temperatures.length; i++) {
                System.out.println("[" + (i + 1) + "] " + temperatures[i]);
            }

            int temperatureInput = promptForChoice(temperatures.length);
            Temperature selectedTemperature = temperatures[temperatureInput - 1];

            // Milk
            MilkType[] milkTypes = MilkType.values();

            System.out.println("\nMilk it for what it's worth.");

            for (int i = 0; i < milkTypes.length; i++) {
                System.out.println("[" + (i + 1) + "] " + milkTypes[i]);
            }

            int milkInput = promptForChoice(milkTypes.length);
            MilkType selectedMilk = milkTypes[milkInput - 1];

            // Sweetness
            Sweetness[] sweetnessLevels = Sweetness.values();

            System.out.println("\nHow sweet are we pretending to be today?");

            for (int i = 0; i < sweetnessLevels.length; i++) {
                System.out.println("[" + (i + 1) + "] " +
                        sweetnessLevels[i].getPercentage() + "%");
            }

            int sweetnessInput = promptForChoice(sweetnessLevels.length);
            Sweetness selectedSweetness = sweetnessLevels[sweetnessInput - 1];

            // Create the custom drink
            CustomBoba customBoba = new CustomBoba(
                    "Custom Boba",
                    selectedSize,
                    selectedTemperature,
                    selectedTeaBase,
                    selectedMilk,
                    new ArrayList<>(),
                    selectedSweetness,
                    new ArrayList<>()
            );

            // Syrup selection
            Syrup[] syrupTypes = Syrup.values();

            while (true) {
                System.out.println("\n          A LITTLE FLAVOR");
                System.out.println("A little flavor never hurt.\n");

                for (int i = 0; i < syrupTypes.length; i++) {
                    System.out.println("[" + (i + 1) + "] " + syrupTypes[i]);
                }

                System.out.println("[" + (syrupTypes.length + 1) + "] That's enough flavor.");

                System.out.println("\nWhat's your flavor?");

                int syrupInput = promptForChoice(syrupTypes.length + 1);

                if (syrupInput == syrupTypes.length + 1) {
                    break;
                }

                Syrup selectedSyrup = syrupTypes[syrupInput - 1];

                customBoba.selectSyrup(selectedSyrup);

                System.out.println("\nA tasteful decision, indeed!");
            }

            // Topping customization goes here

        while (true) {

            System.out.println("\n       THE FINISHING TOUCH");
            System.out.println("Being extra is encouraged here.\n");

            System.out.println("[1] Add a topping");
            System.out.println("[2] Remove a topping");
            System.out.println("[3] Make it extra");
            System.out.println("[4] She's perfect. Add to order!");

            System.out.println("\nHow particular are we feeling today?");

            int customizationInput = promptForChoice(4);

            switch (customizationInput) {

                case 1:
                    ToppingType[] toppingTypes = ToppingType.values();

                    System.out.println("\n       A LITTLE PERSONALITY");
                    System.out.println("More is more, apparently.\n");

                    for (int i = 0; i < toppingTypes.length; i++) {
                        Topping menuTopping = new Topping(toppingTypes[i], false);

                        System.out.printf("[%d] %-25s $%s%n",
                                (i + 1),
                                toppingTypes[i],
                                menuTopping.getPrice(customBoba.getSize()));
                    }

                    System.out.println("\nWhat are we adding?");

                    int toppingInput = promptForChoice(toppingTypes.length);
                    ToppingType selectedTopping = toppingTypes[toppingInput - 1];

                    customBoba.addTopping(selectedTopping);

                    System.out.println("\nA little more personality. Consider it added!\n");
                    break;

                case 2:
                    List<Topping> removalToppings = customBoba.getToppings();

                    System.out.println("\n           LESS IS MORE");
                    System.out.println("A change of heart? We understand.\n");

                    if (removalToppings.isEmpty()) {
                        System.out.println("Nothing to write off. You're in the clear!\n");
                        break;
                    }

                    for (int i = 0; i < removalToppings.size(); i++) {
                        System.out.println("[" + (i + 1) + "] " +
                                removalToppings.get(i).getToppingType() +
                                (removalToppings.get(i).isExtra() ? " (Extra)" : ""));
                    }

                    System.out.println("\nWhat's getting the boot?");

                    int removalInput = promptForChoice(removalToppings.size());

                    ToppingType selectedRemoval =
                            removalToppings.get(removalInput - 1).getToppingType();

                    customBoba.removeTopping(selectedRemoval);

                    System.out.println("\nJust like that, it's history!\n");
                    break;

                case 3:
                    List<Topping> extraToppings = customBoba.getToppings();

                    System.out.println("\n          A LITTLE EXTRA");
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
                        customBoba.requestExtra(selectedExtra.getToppingType());

                        System.out.println("\nA little excessive, but we respect it!\n");
                    }
                    break;

                case 4:
                    currentOrder.addProduct(customBoba);

                    System.out.println("\nA creation of your own? Impeccable taste.");
                    System.out.println("Consider it added!\n");

                    return;
            }
        }

    }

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

    private void checkout(){
            if (currentOrder.isEmpty()) {
                System.out.println("\nA check for what, exactly?");
                System.out.println("You haven't ordered anything!\n");
                return;
            }

            System.out.println("             CHECK, PLEASE!");
            System.out.println("     Taste isn't free, unfortunately.\n");
            System.out.println("-".repeat(50) + "\n");

            displayOrder();

            System.out.println("\n[1] Worth Every Penny");
            System.out.println("[2] A Change of Heart");

            System.out.println("\nShall we make it official?");

            int checkoutInput = promptForChoice(2);

            switch (checkoutInput) {
                case 1:
                    try {
                        receiptManager.saveReceipt(currentOrder);

                        System.out.println("\nConsider yourself served!");
                        System.out.println("Until our next sip!\n");

                        currentOrder = null;

                    } catch (IOException ex) {
                        System.out.println("\nWell, this is awkward...");
                        System.out.println("We couldn't save your receipt.");
                        System.out.println("Your order is still available. Please try again.\n");
                    }
                    break;

                case 2:
                    System.out.println("\nThe drama. The betrayal.");
                    System.out.println("Your order has been cancelled.\n");

                    currentOrder = null;
                    break;
        }

    }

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


} */
package com.bobashop.ui;

import com.bobashop.enums.*;
import com.bobashop.models.*;
import com.bobashop.persistence.ReceiptManager;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



public class UserInterface {
    private Scanner scanner;
    private Order currentOrder;
    private ReceiptManager receiptManager;


    private static final String LAVENDER = "\u001B[38;2;216;197;242m";
    private static final String BLUSH = "\u001B[38;2;242;213;223m";
    private static final String MATCHA = "\u001B[38;2;188;225;204m";
    private static final String MILK_TEA = "\u001B[38;2;244;216;181m";
    private static final String CREAM = "\u001B[38;2;246;240;232m";
    private static final String ROSE = "\u001B[38;2;232;150;150m";

    private static final String BOLD = "\u001B[1m";
    private static final String ITALIC = "\u001B[3m";
    private static final String RESET = "\u001B[0m";


    public UserInterface() {
        scanner = new Scanner(System.in);
        receiptManager = new ReceiptManager();

    }

    public void displayHomeScreen(){



        String userInput = "";

        while (true){
            System.out.println(LAVENDER + BOLD + "      S I P S E R V I C E" + RESET);
            System.out.println(BLUSH + ITALIC + "At your service, one sip at a time" + RESET);
            System.out.println("");
            System.out.println(BLUSH + ITALIC + "Oh, you have taste. This way!" + RESET);
            System.out.println(CREAM + "[1] At Your Service " + RESET);
            System.out.println(CREAM + "[0] Off Duty" + RESET);
            System.out.println();

            System.out.println(MATCHA + BOLD + "Well, What's Tea?" + RESET);
            userInput = scanner.nextLine();

            switch (userInput){
                case "1":
                    System.out.println(MATCHA + "You're in for a treat...\n" + RESET);
                    System.out.println(MATCHA + BOLD + "Who do we have the pleasure of serving?" + RESET);
                    userInput = scanner.nextLine();

                    String customerName = userInput;

                    System.out.println(MATCHA + "Well " + customerName + ", let's chat!\n" + RESET);

                    currentOrder = new Order(customerName);

                    displayOrderScreen();
                    break;

                case "0":
                    System.out.println(MATCHA + "Smooches!" + RESET);
                    return;

                default:
                    System.out.println(ROSE + "Bold choice. Invalid, but bold. Try again.\n" + RESET);
                    break;
            }
        }
    }

    private void displayOrderScreen(){
        String userInput = "";

        while (true) {
            System.out.println(LAVENDER + BOLD + "\n    AT YOUR SERVICE" + RESET);
            System.out.println(MATCHA + BOLD + "What are we sipping today?" + RESET);
            System.out.println();
            System.out.println(CREAM + "[1] The Usual? Never" + RESET);
            System.out.println(CREAM + "[2] The Main Characters" + RESET);
            System.out.println(CREAM + "[3] A Little Refresher" + RESET);
            System.out.println(CREAM + "[4] A Little Bite" + RESET);
            System.out.println(CREAM + "[5] So, Here's the Tea!" + RESET);
            System.out.println(CREAM + "[6] Scratch That!" + RESET);
            System.out.println(CREAM + "[7] Check, Please!" + RESET);
            System.out.println(CREAM + "[0] Service Cancelled" + RESET);
            System.out.println();

            System.out.println(MATCHA + BOLD + "And you want..." + RESET);
            userInput = scanner.nextLine();

            switch (userInput){
                case "1":
                    buildCustomBoba();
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
                    System.out.println(LAVENDER + BOLD + "               SCRATCH THAT!" + RESET);
                    System.out.println(BLUSH + ITALIC + "A change of heart? You haven't even committed.\n" + RESET);
                    System.out.println(LAVENDER + "-".repeat(50) + "\n" + RESET);

                    if (!currentOrder.isEmpty()){
                        displayOrder();

                        System.out.println(MATCHA + BOLD + "Which item are you writing off?" + RESET);
                        int itemRemoval = promptForChoice(currentOrder.getProducts().size());

                        currentOrder.removeProduct(itemRemoval - 1);
                        System.out.println(MATCHA + "Just like that, it's history!" + RESET);
                    } else {
                        System.out.println(ROSE + "Not a sip, not a bite. How tragic.\n" + RESET);
                    }
                    break;

                case "7":
                    checkout();

                    if (currentOrder == null) {
                        return;
                    }
                    break;

                case "0":
                    currentOrder = null;
                    System.out.println(ROSE + "A change of heart? How scandalous!\n" + RESET);
                    return;

                default:
                    System.out.println(ROSE + "Bold choice. Invalid, but bold. Try again.\n" + RESET);
                    break;


            }
        }
    }

    private void buildCustomBoba(){

        System.out.println(LAVENDER + BOLD + "             THE USUAL? NEVER" + RESET);
        System.out.println(BLUSH + ITALIC + "          Particular, aren't we?\n" + RESET);
        System.out.println(LAVENDER + "-".repeat(50) + "\n" + RESET);

        // Display base prices
        System.out.println(MILK_TEA + BOLD + "         THE SIPPING RATES" + RESET);
        System.out.println(MILK_TEA + "SMALL  (16oz)  $4.50" + RESET);
        System.out.println(MILK_TEA + "MEDIUM (20oz)  $5.50" + RESET);
        System.out.println(MILK_TEA + "LARGE  (24oz)  $6.50" + RESET);
        System.out.println(BLUSH + ITALIC + "Premium and extra toppings cost more.\n" + RESET);

        // Size
        Size selectedSize = promptForSize();

        // Tea base
        TeaBase selectedTeaBase = promptForTeaBase();

        // Temperature
        Temperature[] temperatures = Temperature.values();

        System.out.println(MATCHA + BOLD + "\nWhat's the temperature of the situation?" + RESET);

        for (int i = 0; i < temperatures.length; i++) {
            System.out.println(CREAM + "[" + (i + 1) + "] " + temperatures[i] + RESET);
        }

        int temperatureInput = promptForChoice(temperatures.length);
        Temperature selectedTemperature = temperatures[temperatureInput - 1];

        // Milk
        MilkType[] milkTypes = MilkType.values();

        System.out.println(MATCHA + BOLD + "\nMilk it for what it's worth." + RESET);

        for (int i = 0; i < milkTypes.length; i++) {
            System.out.println(CREAM + "[" + (i + 1) + "] " + milkTypes[i] + RESET);
        }

        int milkInput = promptForChoice(milkTypes.length);
        MilkType selectedMilk = milkTypes[milkInput - 1];

        // Sweetness
        Sweetness[] sweetnessLevels = Sweetness.values();

        System.out.println(MATCHA + BOLD + "\nHow sweet are we pretending to be today?" + RESET);

        for (int i = 0; i < sweetnessLevels.length; i++) {
            System.out.println(CREAM + "[" + (i + 1) + "] " +
                    sweetnessLevels[i].getPercentage() + "%" + RESET);
        }

        int sweetnessInput = promptForChoice(sweetnessLevels.length);
        Sweetness selectedSweetness = sweetnessLevels[sweetnessInput - 1];

        // Create the custom drink
        CustomBoba customBoba = new CustomBoba(
                "Custom Boba",
                selectedSize,
                selectedTemperature,
                selectedTeaBase,
                selectedMilk,
                new ArrayList<>(),
                selectedSweetness,
                new ArrayList<>()
        );

        // Syrup selection
        Syrup[] syrupTypes = Syrup.values();

        while (true) {
            System.out.println(LAVENDER + BOLD + "\n          A LITTLE FLAVOR" + RESET);
            System.out.println(BLUSH + ITALIC + "A little flavor never hurt.\n" + RESET);

            for (int i = 0; i < syrupTypes.length; i++) {
                System.out.println(CREAM + "[" + (i + 1) + "] " + syrupTypes[i] + RESET);
            }

            System.out.println(CREAM + "[" + (syrupTypes.length + 1) + "] That's enough flavor." + RESET);

            System.out.println(MATCHA + BOLD + "\nWhat's your flavor?" + RESET);

            int syrupInput = promptForChoice(syrupTypes.length + 1);

            if (syrupInput == syrupTypes.length + 1) {
                break;
            }

            Syrup selectedSyrup = syrupTypes[syrupInput - 1];

            customBoba.selectSyrup(selectedSyrup);

            System.out.println(MATCHA + "\nA tasteful decision, indeed!" + RESET);
        }

        // Topping customization goes here

        while (true) {

            System.out.println(LAVENDER + BOLD + "\n          THE FINISHING TOUCH" + RESET);
            System.out.println(BLUSH + ITALIC + "Being extra is encouraged here.\n" + RESET);

            System.out.println(CREAM + "[1] Add a topping" + RESET);
            System.out.println(CREAM + "[2] Remove a topping" + RESET);
            System.out.println(CREAM + "[3] Make it extra" + RESET);
            System.out.println(CREAM + "[4] She's perfect. Add to order!" + RESET);

            System.out.println(MATCHA + BOLD + "\nHow particular are we feeling today?" + RESET);

            int customizationInput = promptForChoice(4);

            switch (customizationInput) {

                case 1:
                    ToppingType[] toppingTypes = ToppingType.values();

                    System.out.println(LAVENDER + BOLD + "\n     A LITTLE PERSONALITY" + RESET);
                    System.out.println(BLUSH + ITALIC + "More is more, apparently.\n" + RESET);

                    for (int i = 0; i < toppingTypes.length; i++) {
                        Topping menuTopping = new Topping(toppingTypes[i], false);

                        System.out.printf(CREAM + "[%d] %-25s " + MILK_TEA + "$%s" + RESET + "%n",
                                (i + 1),
                                toppingTypes[i],
                                menuTopping.getPrice(customBoba.getSize()));
                    }

                    System.out.println(MATCHA + BOLD + "\nWhat are we adding?" + RESET);

                    int toppingInput = promptForChoice(toppingTypes.length);
                    ToppingType selectedTopping = toppingTypes[toppingInput - 1];

                    customBoba.addTopping(selectedTopping);

                    System.out.println(MATCHA + "\nA little more personality. Consider it added!\n" + RESET);
                    break;

                case 2:
                    List<Topping> removalToppings = customBoba.getToppings();

                    System.out.println(LAVENDER + BOLD + "\n                LESS IS MORE" + RESET);
                    System.out.println(BLUSH + ITALIC + "A change of heart? We understand.\n" + RESET);

                    if (removalToppings.isEmpty()) {
                        System.out.println(ROSE + "Nothing to write off. You're in the clear!\n" + RESET);
                        break;
                    }

                    for (int i = 0; i < removalToppings.size(); i++) {
                        System.out.println(CREAM + "[" + (i + 1) + "] " +
                                removalToppings.get(i).getToppingType() +
                                (removalToppings.get(i).isExtra() ? " (Extra)" : "") + RESET);
                    }

                    System.out.println(MATCHA + BOLD + "\nWhat's getting the boot?" + RESET);

                    int removalInput = promptForChoice(removalToppings.size());

                    ToppingType selectedRemoval =
                            removalToppings.get(removalInput - 1).getToppingType();

                    customBoba.removeTopping(selectedRemoval);

                    System.out.println(MATCHA + "\nJust like that, it's history!\n" + RESET);
                    break;

                case 3:
                    List<Topping> extraToppings = customBoba.getToppings();

                    System.out.println(LAVENDER + BOLD + "\n          A LITTLE EXTRA" + RESET);
                    System.out.println(BLUSH + ITALIC + "        Extra? Naturally.\n" + RESET);

                    if (extraToppings.isEmpty()) {
                        System.out.println(ROSE + "Extra of nothing? That's a first!\n" + RESET);
                        break;
                    }

                    for (int i = 0; i < extraToppings.size(); i++) {
                        System.out.println(CREAM + "[" + (i + 1) + "] " +
                                extraToppings.get(i).getToppingType() +
                                (extraToppings.get(i).isExtra() ? " (Extra)" : "") + RESET);
                    }

                    System.out.println(MATCHA + BOLD + "\nWhat can't you get enough of?" + RESET);

                    int extraInput = promptForChoice(extraToppings.size());

                    Topping selectedExtra = extraToppings.get(extraInput - 1);

                    if (selectedExtra.isExtra()) {
                        System.out.println(ROSE + "\nAlready extra. How much more dramatic can we get?\n" + RESET);
                    } else {
                        customBoba.requestExtra(selectedExtra.getToppingType());

                        System.out.println(MATCHA + "\nA little excessive, but we respect it!\n" + RESET);
                    }
                    break;

                case 4:
                    currentOrder.addProduct(customBoba);

                    System.out.println(MATCHA + "\nA creation of your own? Impeccable taste." + RESET);
                    System.out.println(MATCHA + "Consider it added!\n" + RESET);

                    return;
            }
        }

    }

    private void selectSignatureBoba(){
        SignatureRecipe[] signatureRecipes = SignatureRecipe.values();

        System.out.println(LAVENDER + BOLD + "               THE MAIN CHARACTER!" + RESET);
        System.out.println(BLUSH + ITALIC + "           We spilled that rumor" + RESET);
        System.out.println(LAVENDER + "-".repeat(50) + "\n" + RESET);

        for (int i = 0; i < signatureRecipes.length; i++) {
            System.out.println(CREAM + "[" + (i + 1) + "] " +
                    signatureRecipes[i].getDisplayName() + RESET);
        }

        System.out.println(MILK_TEA + BOLD + "\n      THE SIPPING RATES" + RESET);

        for (Size size : Size.values()) {
            SignatureBoba menuSignature = new SignatureBoba(signatureRecipes[0], size);

            System.out.printf(CREAM + "%-10s (%doz)  " + MILK_TEA + "$%s" + RESET + "%n",
                    size,
                    size.getOunces(),
                    menuSignature.getPrice());
        }
        System.out.println(MATCHA + BOLD + "Who's stealing the spotlight today?" + RESET);

        int signatureInput = promptForChoice(signatureRecipes.length);

        SignatureRecipe selectedSignature = signatureRecipes[signatureInput - 1];

        SignatureBoba signatureBoba = new SignatureBoba(selectedSignature, promptForSize());

        while (true){
            while (true) {
                System.out.println(LAVENDER + BOLD + "       A LITTLE PERSONAL TOUCH" + RESET);
                System.out.println(BLUSH + ITALIC + "        Particular, aren't we?\n" + RESET);

                System.out.println(CREAM + "[1] Add a topping" + RESET);
                System.out.println(CREAM + "[2] Remove a topping" + RESET);
                System.out.println(CREAM + "[3] Make it extra" + RESET);
                System.out.println(CREAM + "[4] She's perfect. Add to order!" + RESET);

                System.out.println(MATCHA + BOLD + "\nHow particular are we feeling today?" + RESET);

                int customizationInput = promptForChoice(4);

                switch (customizationInput) {
                    case 1:
                        ToppingType[] toppingTypes = ToppingType.values();

                        System.out.println(LAVENDER + BOLD + "\n      THE FINISHING TOUCH" + RESET);
                        System.out.println(BLUSH + ITALIC + "Being extra is encouraged here.\n" + RESET);

                        for (int i = 0; i < toppingTypes.length; i++) {
                            System.out.println(CREAM + "[" + (i + 1) + "] " + toppingTypes[i] + RESET);
                        }

                        System.out.println(MATCHA + BOLD + "\nWhat are we adding?" + RESET);
                        int toppingInput = promptForChoice(toppingTypes.length);

                        ToppingType selectedTopping = toppingTypes[toppingInput - 1];

                        signatureBoba.addTopping(selectedTopping);

                        System.out.println(MATCHA + "\nA little more personality. Consider it added!\n" + RESET);
                        break;

                    case 2:
                        List<Topping> removalToppings = signatureBoba.getToppings();

                        System.out.println(LAVENDER + BOLD + "\n      LESS IS MORE" + RESET);
                        System.out.println(BLUSH + ITALIC + "A change of heart? We understand.\n" + RESET);

                        if (removalToppings.isEmpty()) {
                            System.out.println(ROSE + "Nothing to write off. You're in the clear!\n" + RESET);
                            break;
                        }

                        for (int i = 0; i < removalToppings.size(); i++) {
                            System.out.println(CREAM + "[" + (i + 1) + "] " +
                                    removalToppings.get(i).getToppingType() + RESET);
                        }

                        System.out.println(MATCHA + BOLD + "\nWhat's getting the boot?" + RESET);
                        int removalInput = promptForChoice(removalToppings.size());

                        ToppingType selectedRemoval = removalToppings.get(removalInput - 1).getToppingType();

                        signatureBoba.removeTopping(selectedRemoval);

                        System.out.println(MATCHA + "\nJust like that, it's history!\n" + RESET);
                        break;

                    case 3:
                        List<Topping> extraToppings = signatureBoba.getToppings();

                        System.out.println(LAVENDER + BOLD + "\n      A LITTLE EXTRA" + RESET);
                        System.out.println(BLUSH + ITALIC + "Extra? Naturally.\n" + RESET);

                        if (extraToppings.isEmpty()) {
                            System.out.println(ROSE + "Extra of nothing? That's a first!\n" + RESET);
                            break;
                        }

                        for (int i = 0; i < extraToppings.size(); i++) {
                            System.out.println(CREAM + "[" + (i + 1) + "] " +
                                    extraToppings.get(i).getToppingType() +
                                    (extraToppings.get(i).isExtra() ? " (Extra)" : "") + RESET);
                        }

                        System.out.println(MATCHA + BOLD + "\nWhat can't you get enough of?" + RESET);
                        int extraInput = promptForChoice(extraToppings.size());

                        Topping selectedExtra = extraToppings.get(extraInput - 1);

                        if (selectedExtra.isExtra()) {
                            System.out.println(ROSE + "\nAlready extra. How much more dramatic can we get?\n" + RESET);
                        } else {
                            signatureBoba.requestExtra(selectedExtra.getToppingType());
                            System.out.println(MATCHA + "\nA little excessive, but we respect it!\n" + RESET);
                        }
                        break;

                    case 4:
                        currentOrder.addProduct(signatureBoba);
                        System.out.println(MATCHA + "\n" + signatureBoba.getName() +
                                "? A star in the making. Consider it added!\n" + RESET);
                        return;
                }
            }

        }


    }

    private void displayOrder(){
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("h:mm a");

        System.out.println(LAVENDER + BOLD + "           SO, HERE'S THE TEA!" + RESET);
        System.out.println(BLUSH + ITALIC + "Let's see what you've gotten yourself into\n" + RESET);
        System.out.println(LAVENDER + "-".repeat(50) + "\n" + RESET);

        if(currentOrder.isEmpty()){
            System.out.println(ROSE + "No tea to spill just yet. Your order is empty!\n" + RESET);
        }else{
            System.out.println(CREAM + "Customer: " + currentOrder.getCustomerName() + RESET);
            System.out.println(CREAM + "Date: " + currentOrder.getDateTime().format(dateFormatter) + RESET);
            System.out.println(CREAM + "Time: " + currentOrder.getDateTime().format(timeFormatter) + RESET);
            System.out.println(LAVENDER + "-".repeat(50) + "\n" + RESET);

            List<Product> products = currentOrder.getProducts();
            for(int i = 0; i < products.size(); i++){
                System.out.printf(CREAM + "[%d] %-30s" + MILK_TEA + "%10s" + RESET + "%n",
                        (i + 1),
                        products.get(i).getName(),
                        "$" + products.get(i).getPrice());

                String details = products.get(i).getDetails();
                int nameLength = products.get(i).getName().length();
                details = details.substring(nameLength);

                details = details.strip();

                if (!details.isEmpty()){
                    System.out.println(CREAM + details + RESET);
                    System.out.println("");
                }
            }
            System.out.println(LAVENDER + "-".repeat(50) + RESET);
            System.out.printf(MILK_TEA + BOLD + "%-34s%10s" + RESET + "%n", "THE DAMAGE:", "$" + currentOrder.getTotal());
        }
    }

    private void addRefresher(){
        RefresherType[] refresherTypes = RefresherType.values();

        System.out.println(LAVENDER + BOLD + "      A LITTLE REFRESHER" + RESET);
        System.out.println(BLUSH + ITALIC + "A little refresh wouldn't hurt" + RESET);
        System.out.println(LAVENDER + "-".repeat(50) + "\n" + RESET);

        for (int i = 0; i < refresherTypes.length; i++) {
            System.out.println(CREAM + "[" + (i + 1) + "] " +
                    refresherTypes[i].getDisplayName() + RESET);
        }

        System.out.println(MILK_TEA + BOLD + "\n      THE SIPPING RATES" + RESET);

        for (Size size : Size.values()) {
            Refresher menuRefresher = new Refresher(refresherTypes[0], size);

            System.out.printf(CREAM + "%-10s (%doz)  " + MILK_TEA + "$%s" + RESET + "%n",
                    size,
                    size.getOunces(),
                    menuRefresher.getPrice());
        }

        System.out.println(MATCHA + BOLD + "What's refreshing you today?" + RESET);

        int refresherInput = promptForChoice(refresherTypes.length);

        RefresherType selectedRefresher = refresherTypes[refresherInput - 1];

        Refresher refresher = new Refresher(selectedRefresher, promptForSize());

        currentOrder.addProduct(refresher);
        System.out.println(MATCHA + "\n" + refresher.getName() + "? Impeccable taste, as expected. Consider it added!\n" + RESET);
    }
    private void addSnack(){
        SnackType[] snackTypes = SnackType.values();

        System.out.println(LAVENDER + BOLD + "      A LITTLE BITE" + RESET);
        System.out.println(BLUSH + ITALIC + "Because sipping isn't enough" + RESET);
        System.out.println(LAVENDER + "-".repeat(50) + "\n" + RESET);

        for (int i = 0; i < snackTypes.length; i++) {
            Snack menuSnack = new Snack(snackTypes[i]);

            System.out.printf(CREAM + "[%d] %-25s " + MILK_TEA + "$%s" + RESET + "%n",
                    (i + 1),
                    snackTypes[i].getDisplayName(),
                    menuSnack.getPrice());
        }
        System.out.println(MATCHA + BOLD + "What are we nibbling on?" + RESET);

        int snackInput = promptForChoice(snackTypes.length);

        SnackType selectedSnack = snackTypes[snackInput - 1];

        Snack snack = new Snack(selectedSnack);

        currentOrder.addProduct(snack);
        System.out.println(MATCHA + "\n" + snack.getName() + "? A little indulgence never hurt. Consider it added!\n" + RESET);
    }

    private void checkout(){
        if (currentOrder.isEmpty()) {
            System.out.println(ROSE + "\nA check for what, exactly?" + RESET);
            System.out.println(ROSE + "You haven't ordered anything!\n" + RESET);
            return;
        }

        System.out.println(LAVENDER + BOLD + "             CHECK, PLEASE!" + RESET);
        System.out.println(BLUSH + ITALIC + "     Taste isn't free, unfortunately." + RESET);
        System.out.println(LAVENDER + "-".repeat(50) + "\n" + RESET);

        displayOrder();

        System.out.println(CREAM + "\n[1] Worth Every Penny" + RESET);
        System.out.println(CREAM + "[2] A Change of Heart" + RESET);

        System.out.println(MATCHA + BOLD + "\nShall we make it official?" + RESET);

        int checkoutInput = promptForChoice(2);

        switch (checkoutInput) {
            case 1:
                try {
                    receiptManager.saveReceipt(currentOrder);

                    System.out.println(MATCHA + "\nConsider yourself served!" + RESET);
                    System.out.println(MATCHA + "Until our next sip!\n" + RESET);

                    currentOrder = null;

                } catch (IOException ex) {
                    System.out.println(ROSE + "\nWell, this is awkward..." + RESET);
                    System.out.println(ROSE + "We couldn't save your receipt." + RESET);
                    System.out.println(ROSE + "Your order is still available. Please try again.\n" + RESET);
                }
                break;

            case 2:
                System.out.println(ROSE + "\nThe drama. The betrayal." + RESET);
                System.out.println(ROSE + "Your order has been cancelled.\n" + RESET);

                currentOrder = null;
                break;
        }

    }

    private Size promptForSize(){
        //dynamic menu, so I can add if I add anything, I don't
        //have to change anything here.
        Size[] sizes = Size.values();

        for (int i = 0; i < sizes.length; i++) {
            System.out.println(CREAM + "[" + (i + 1) + "] " + sizes[i] +
                    " (" + sizes[i].getOunces() + "oz)" + RESET);
        }
        System.out.println(MATCHA + BOLD + "How thirsty are we, really?" + RESET);

        int sizeInput=promptForChoice(sizes.length);

        return sizes[sizeInput - 1];
    }

    private TeaBase promptForTeaBase(){
        TeaBase[] teaBases = TeaBase.values();

        System.out.println(MATCHA + BOLD + "What's your Type?" + RESET);
        for (int i = 0; i < teaBases.length; i++) {
            System.out.println(CREAM + "[" + (i + 1) + "] " + teaBases[i] + RESET);
        }
        System.out.println(MATCHA + BOLD + "Don't keep us on the edge of our seats!" + RESET);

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
                    System.out.println(ROSE + "Bold choice. Invalid, but bold. Try again.\n" + RESET);
                }
            }catch (NumberFormatException ex){
                System.out.println(ROSE + "Numbers, darling. We're not writing a novel.\n" + RESET);
            }
        }
    }


}

