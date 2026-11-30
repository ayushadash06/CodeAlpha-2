
import java.util.ArrayList;
import java.util.Scanner;

class Stock {
    String symbol;
    String companyName;
    double price;

    Stock(String symbol, String companyName, double price) {
        this.symbol = symbol;
        this.companyName = companyName;
        this.price = price;
    }

    void displayStock() {
        System.out.printf("%-12s %-30s Rs. %.2f%n",
                symbol, companyName, price);
    }
}

class Transaction {
    String type;
    String stockSymbol;
    int quantity;
    double price;
    double total;

    Transaction(String type, String stockSymbol,
                int quantity, double price) {
        this.type = type;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.price = price;
        this.total = quantity * price;
    }

    void displayTransaction() {
        System.out.printf("%-8s %-12s Quantity: %-5d Price: Rs. %-10.2f Total: Rs. %.2f%n",
                type, stockSymbol, quantity, price, total);
    }
}

class User {
    String name;
    double balance;

    ArrayList<Stock> portfolio = new ArrayList<>();
    ArrayList<Integer> holdings = new ArrayList<>();
    ArrayList<Transaction> transactions = new ArrayList<>();

    User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void buyStock(Stock stock, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        double cost = stock.price * quantity;

        if (balance >= cost) {

            balance -= cost;

            int index = -1;

            for (int i = 0; i < portfolio.size(); i++) {
                if (portfolio.get(i).symbol.equals(stock.symbol)) {
                    index = i;
                    break;
                }
            }

            if (index == -1) {
                portfolio.add(stock);
                holdings.add(quantity);
            } else {
                holdings.set(index, holdings.get(index) + quantity);
            }

            transactions.add(new Transaction(
                    "BUY", stock.symbol, quantity, stock.price));

            System.out.println("\nStock purchased successfully!");
            System.out.println("Total amount paid: Rs. " + cost);
            System.out.println("Remaining balance: Rs. " + balance);

        } else {
            System.out.println("Insufficient balance!");
        }
    }

    void sellStock(Stock stock, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        int index = -1;

        for (int i = 0; i < portfolio.size(); i++) {
            if (portfolio.get(i).symbol.equals(stock.symbol)) {
                index = i;
                break;
            }
        }

        if (index == -1 || holdings.get(index) < quantity) {
            System.out.println("You do not have enough shares!");
            return;
        }

        double amount = stock.price * quantity;

        balance += amount;

        holdings.set(index, holdings.get(index) - quantity);

        transactions.add(new Transaction(
                "SELL", stock.symbol, quantity, stock.price));

        if (holdings.get(index) == 0) {
            portfolio.remove(index);
            holdings.remove(index);
        }

        System.out.println("\nStock sold successfully!");
        System.out.println("Total amount received: Rs. " + amount);
        System.out.println("Available balance: Rs. " + balance);
    }

    void displayPortfolio() {

        System.out.println("\n========== MY PORTFOLIO ==========");

        double portfolioValue = 0;

        if (portfolio.isEmpty()) {
            System.out.println("Your portfolio is empty.");
        }

        for (int i = 0; i < portfolio.size(); i++) {

            Stock stock = portfolio.get(i);
            int quantity = holdings.get(i);

            double value = stock.price * quantity;
            portfolioValue += value;

            System.out.printf("%-12s %-30s Quantity: %-5d Value: Rs. %.2f%n",
                    stock.symbol, stock.companyName, quantity, value);
        }

        System.out.println("----------------------------------");
        System.out.printf("Available Balance: Rs. %.2f%n", balance);
        System.out.printf("Portfolio Value: Rs. %.2f%n", portfolioValue);
        System.out.printf("Total Account Value: Rs. %.2f%n",
                balance + portfolioValue);

        System.out.println("==================================");
    }

    void displayTransactions() {

        System.out.println("\n========== TRANSACTION HISTORY ==========");

        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        for (Transaction t : transactions) {
            t.displayTransaction();
        }
    }
}

public class StockTrading {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Stock> market = new ArrayList<>();

    static void displayMarket() {

        System.out.println("\n========== STOCK MARKET ==========");

        System.out.printf("%-5s %-12s %-30s %s%n",
                "No.", "Symbol", "Company", "Price");

        for (int i = 0; i < market.size(); i++) {

            Stock s = market.get(i);

            System.out.printf("%-5d %-12s %-30s Rs. %.2f%n",
                    (i + 1), s.symbol, s.companyName, s.price);
        }

        System.out.println("==================================");
    }

    static Stock selectStock() {

        displayMarket();

        System.out.print("\nSelect stock number (0 to cancel): ");

        int choice = sc.nextInt();

        if (choice == 0) {
            return null;
        }

        if (choice < 1 || choice > market.size()) {
            System.out.println("Invalid stock selection!");
            return null;
        }

        return market.get(choice - 1);
    }

    public static void main(String[] args) {

        market.add(new Stock("TCS",
                "Tata Consultancy Services", 3500));

        market.add(new Stock("INFY",
                "Infosys", 1800));

        market.add(new Stock("RELIANCE",
                "Reliance Industries", 1400));

        market.add(new Stock("WIPRO",
                "Wipro", 500));

        market.add(new Stock("HDFC",
                "HDFC Bank", 1700));

        System.out.println("========== STOCK TRADING PLATFORM ==========");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        User user = new User(name, 100000);

        int choice;

        do {

            System.out.println("\nWelcome, " + user.name);

            System.out.println("\n1. Display Market Data");
            System.out.println("2. Buy Stocks");
            System.out.println("3. Sell Stocks");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transaction History");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayMarket();
                    break;

                case 2: {

                    Stock stock = selectStock();

                    if (stock != null) {

                        System.out.println("\nSelected: " +
                                stock.companyName);

                        System.out.print("Enter quantity: ");
                        int quantity = sc.nextInt();

                        user.buyStock(stock, quantity);
                    }

                    break;
                }

                case 3: {

                    Stock stock = selectStock();

                    if (stock != null) {

                        System.out.println("\nSelected: " +
                                stock.companyName);

                        System.out.print("Enter quantity: ");
                        int quantity = sc.nextInt();

                        user.sellStock(stock, quantity);
                    }

                    break;
                }

                case 4:
                    user.displayPortfolio();
                    break;

                case 5:
                    user.displayTransactions();
                    break;

                case 6:
                    System.out.println("\nThank you for using Stock Trading Platform!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
