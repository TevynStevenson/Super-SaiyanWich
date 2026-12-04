# Super Saiyan-Wich

Super Saiyan-Wich is a Java console deli ordering application that lets customers build custom sandwiches, add drinks and chips, review an order summary, and confirm or cancel checkout. When an order is confirmed, the app generates a receipt text file.

The app also includes a Super Saiyan-themed console experience with ANSI colors, a startup power-up animation, and a checkout power level display.

## Features

- **Themed Startup** - Displays a Super Saiyan title and power-up animation when the app starts.
- **Styled Home Screen** - Uses colored console borders and menu text.
- **New Order Flow** - Start a new order from the home screen.
- **Custom Sandwich Builder** - Choose bread, size, meats, cheeses, toppings, sauces, sides, and whether the sandwich is toasted.
- **Add Drinks** - Select a drink size and flavor.
- **Add Chips** - Select a chip type.
- **Checkout Summary** - Display all order items, the order total, and a fun power level.
- **Receipt Generation** - Save a receipt file when an order is confirmed.
- **Cancel Order** - Clear the current order and return to the home screen or exit the app.

## Tech Stack

- **Java 17**
- **Maven**
- **BigDecimal** for pricing calculations
- **Java I/O** (`FileWriter`, `BufferedWriter`) for writing receipt files
- **Java Time** (`LocalDateTime`, `DateTimeFormatter`) for receipt timestamps
- **ANSI escape codes** for colored console output

## Project Structure

```text
Super-SaiyanWich/
├── docs/
│   ├── Initial UML Digram made with MermaidAi.png
│   └── Final UML Diagram made with LucidChart.png
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/pluralsight/
│   │           ├── ConsoleColors.java
│   │           ├── SuperSaiyanWichApp.java
│   │           ├── models/
│   │           │   ├── Chips.java
│   │           │   ├── Customer.java
│   │           │   ├── Drink.java
│   │           │   ├── Order.java
│   │           │   ├── Product.java
│   │           │   ├── Sandwich.java
│   │           │   └── Toppings.java
│   │           ├── ui/
│   │           │   ├── CheckoutScreen.java
│   │           │   ├── ChipScreen.java
│   │           │   ├── DrinkScreen.java
│   │           │   ├── HomeScreen.java
│   │           │   ├── OrderScreen.java
│   │           │   └── SandwichScreen.java
│   │           └── util/
│   │               ├── Receipt.java
│   │               └── ReceiptWriter.java
│   └── test/
│       └── java/
│           └── com/pluralsight/
│               └── SandwichTests.java
├── .gitignore
├── pom.xml
└── README.md
```

## Application Flow

1. Launch the app from `SuperSaiyanWichApp`.
2. The app displays the Super Saiyan title and power-up animation.
3. The home screen displays options to start a new order or exit.
4. Starting a new order creates a `Customer` and an `Order`.
5. The order screen lets the user add sandwiches, drinks, or chips.
6. Checkout displays the full order summary, order total, and power level.
7. The user can confirm the order to save a receipt, or cancel the order.

## Pricing

### Sandwich Base Price

| Size | Price |
|------|-------|
| 4"   | $5.50 |
| 8"   | $7.00 |
| 12"  | $8.50 |

### Meats

| Size | Regular Meat | Extra Meat |
|------|--------------|------------|
| 4"   | $1.00        | $0.50      |
| 8"   | $2.00        | $1.00      |
| 12"  | $3.00        | $1.50      |

### Cheese

| Size | Regular Cheese | Extra Cheese |
|------|----------------|--------------|
| 4"   | $0.75          | $0.30        |
| 8"   | $1.50          | $0.60        |
| 12"  | $2.25          | $0.90        |

### Drinks

| Size   | Price |
|--------|-------|
| Small  | $2.00 |
| Medium | $2.50 |
| Large  | $3.00 |

### Chips

| Item  | Price |
|-------|-------|
| Chips | $1.50 |

## Receipt

When an order is confirmed, the app creates a receipt file with a name like:

```text
receipt-yyyyMMdd-HHmmss.txt
```

The receipt includes:

- Receipt date/time
- Customer ID
- Item details
- Order total

## How to Run

### IntelliJ IDEA

1. Open the project in IntelliJ IDEA.
2. Make sure the project SDK is set to **Java 17**.
3. Let Maven import/download dependencies.
4. Run the `main` method in:

   ```text
   src/main/java/com/pluralsight/SuperSaiyanWichApp.java
   ```

### Maven / Command Line

If Maven is installed and configured:

```bash
mvn clean compile
```

Then run the compiled main class from your IDE, or use your preferred Java run configuration targeting:

```text
com.pluralsight.SuperSaiyanWichApp
```

## UML Diagrams

- **Initial UML:** `docs/Initial UML Digram made with MermaidAi.png`
- **Final UML:** `docs/Final UML Diagram made with LucidChart.png`

## Key Classes

- **`SuperSaiyanWichApp`** - Application entry point; starts the themed title/power-up and launches the home screen.
- **`ConsoleColors`** - Utility class for ANSI colors, borders, title, power-up animation, and power level display.
- **`Product`** - Abstract base class for purchasable items.
- **`Sandwich`, `Drink`, `Chips`, `Toppings`** - Product types with pricing/details.
- **`Customer`** - Represents a customer and can place an order.
- **`Order`** - Stores order items and calculates the order total.
- **`HomeScreen`, `OrderScreen`, `CheckoutScreen`** - Main console UI flow.
- **`SandwichScreen`, `DrinkScreen`, `ChipScreen`** - User input screens for building items.
- **`ReceiptWriter` / `Receipt`** - Generates and saves receipt files.
