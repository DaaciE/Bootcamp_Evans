# 🧋 SipService

### At your service, one sip at a time.

*Serving tea, not drama.*

![SipService website design concept](website-concept.png)

*Future website concept — the current application is a Java console POS, not a live website. Product photography and presentation are illustrative.*

## About

SipService is a Java-based point-of-sale application for a modern
boutique boba shop with a playful, room-service-inspired experience.
Developed as my second capstone project, it combines object-oriented
programming with my interests in branding, creativity, and user
experience.

## Features

| Menu                | Function                                 |
|---------------------|------------------------------------------|
| The Usual? Never    | Build a custom boba             |
| The Main Characters | Signature boba and topping customization |
| A Little Refresher  | Refreshers                               |
| A Little Bite       | Snacks                                   |
| So, Here’s the Tea! | View order and total                     |
| Scratch That!       | Remove products                          |
| Check, Please!      | Confirm checkout and save a receipt    |
| Service Cancelled   | Cancel without saving a receipt          |

## Menu

**Signature boba:** Brown Sugar Bliss, Berry in Love.

**Refreshers:** Strawberry Lemonade, Mango Passion, Peach Hibiscus,
Blueberry Breeze.

**Snacks:** Mochi, Onigiri, Kimbap, Mango Sticky Rice.

Boba customization supports three sizes (16, 20, 24 oz),
hot or cold temperatures, four tea bases, milk options, five sweetness
levels, seven syrups, and pearl, foam, and regular toppings with extra
portions.

## Architecture

| Class          | Responsibility                                       |
|----------------|------------------------------------------------------|
| Product        | Abstract parent for purchasable items                |
| BobaDrink      | Abstract parent for shared boba behavior and pricing |
| CustomBoba     | Custom drink configuration                           |
| SignatureBoba  | Predefined drinks with customizable toppings         |
| Refresher      | Size-based beverage pricing                          |
| Snack          | Fixed-price snacks                                   |
| Topping        | Topping categories, pricing and extra portions       |
| Order          | Product collection and total calculation             |
| ReceiptManager | Receipt formatting and persistence                   |
| UserInterface  | Menus and input validation                           |
| Main           | Application entry point                              |

![SipService class diagram](sipservice-uml.png)

*Class design diagram from the development phase; checkout and custom boba methods are now implemented. The later ANSI styling constants are not shown.*

## The Four Pillars of OOP

| Pillar | Where I used it | Why it matters |
|---|---|---|
| Encapsulation | Private fields in `Order`, `Topping` and product models; controlled methods such as `addProduct()` and `removeProduct()` | Keeps state changes within the responsible object. |
| Abstraction | Abstract `Product` defines `getPrice()` and `getDetails()`; abstract `BobaDrink` centralizes common drink behavior | Lets callers work with a shared contract without knowing every pricing rule. |
| Inheritance | `CustomBoba` and `SignatureBoba` extend `BobaDrink`; `BobaDrink`, `Refresher` and `Snack` extend `Product` | Reuses shared behavior instead of duplicating it across products. |
| Polymorphism | `Order` stores a `List<Product>` and calls `getPrice()` on each product | Each product supplies its own pricing behavior while the order uses one common type. |

I also applied separation of concerns: `UserInterface` handles interaction, models handle business rules, and `ReceiptManager` handles file persistence. An order **has a** collection of products, and a boba drink **has a** collection of toppings; toppings are not standalone products.

## Interesting Feature: Dynamic Signature Recipes

Rather than creating a class for each signature drink, I designed a
SignatureRecipe enum to store predefined ingredients and create
individual SignatureBoba objects. The menu retrieves its options
dynamically from the enum, so new recipes can appear without manually
adding menu options. Independent drink objects allow topping
customization without changing the original recipe or other orders.

## Pricing and Receipts

BigDecimal supports accurate decimal monetary calculations. Product
prices follow their own pricing rules, and Order calculates the total
polymorphically.

ReceiptManager formats customer names, dates, times, products,
customization details, prices and totals. Individual receipts are stored
in a `receipts` directory using `yyyyMMdd-HHmmss.txt`. Receipts are saved on confirmed checkout; cancelling an order does not save a receipt. If saving fails, the order is retained.

## Technologies

Java, IntelliJ IDEA, JUnit, Git, GitHub, Java Collections, File I/O,
BigDecimal, LocalDateTime, DateTimeFormatter and enums.

## Testing

JUnit and manual testing cover product and topping pricing,
customization, signature recipe independence, order totals, removal,
receipt formatting and persistence, input validation, menu navigation
and cancellation.

## Console Experience

![Illustrative preview of the home and order menus](console-preview.png)

*Recreated visual preview based on the styled Java source. Actual colors depend on the console’s ANSI support.*

## Brand Identity

SipService combines boutique hospitality with a sophisticated, playful
and slightly sassy personality.

| Color          | Hex      |
|----------------|----------|
| Lavender       | \#D8C5F2 |
| Blush Pink     | \#F2D5DF |
| Matcha Green   | \#BCE1CC |
| Milk Tea Beige | \#F4D8B5 |
| Dark Charcoal  | \#242329 |
| Cream          | \#F6F0E8 |

## Getting Started

1.  Clone or download the repository.
2.  Open the project in IntelliJ IDEA.
3.  Configure a compatible Java SDK and allow dependencies to load.
4.  Run the Main class.
5.  Start sipping!

## How to Use SipService

1. Run `Main` in IntelliJ IDEA. Choose `[1] At Your Service` and enter a customer name.
2. Choose a product from the order menu:
   - `[1] The Usual? Never` — select size, tea, temperature, milk, sweetness and optional syrups. Select the final syrup option to continue, then add, remove or request extra toppings. Choose option 4 to add the finished drink.
   - `[2] The Main Characters` — choose a signature recipe and size, customize toppings if desired, and add it to the order.
   - `[3] A Little Refresher` or `[4] A Little Bite` — select a refresher and size or a snack.
3. Choose `[5] So, Here's the Tea!` to review details and total, or `[6] Scratch That!` to remove a product by its displayed number.
4. Choose `[7] Check, Please!`, then `[1] Worth Every Penny` to confirm or `[2] A Change of Heart` to cancel. Confirmed orders save a text receipt in `receipts/` relative to the application's working directory.
5. Choose `[0] Service Cancelled` to abandon an order, or `[0] Off Duty` on the home screen to exit.

### Example order

| Product | Price |
|---|---:|
| Medium Brown Sugar Bliss | $8.00 |
| Medium Mango Passion Refresher | $3.75 |
| Mochi | $3.50 |
| **Total** | **$15.25** |

### Testing notes

Custom boba, signature drinks, refreshers, snacks, order review and removal have passed manual tests during development. Receipt creation was confirmed. Full checkout cancellation and error-path regression testing should be confirmed before release. ANSI colors are presentation-only and are not written to receipt files.

## Future Improvements

- Expand signature recipes and display individual recipe pricing.
- Improve duplicate topping handling.
- Explore additional customization and a graphical interface.
- Continue refining the customer experience.

## What I Learned

Building SipService challenged me to think beyond simply making my code
work. I learned to approach application design intentionally, identify
relationships between classes, separate responsibilities and create
reusable functionality. I strengthened my understanding of inheritance,
polymorphism, abstraction, collections, enums, exception handling and
file persistence.

One of my biggest takeaways is that understanding why something works is
just as important to me as getting it to work.

SipService represents both my technical growth and my ability to
incorporate creativity into technology.

------------------------------------------------------------------------

**SipService — At your service, one sip at a time.** 🧋
