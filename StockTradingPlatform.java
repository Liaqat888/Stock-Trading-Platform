import java.util.*;

// Stock class
class Stock {
    String symbol;
    double price;

    Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
}
class Portfolio {
    Map<String, Integer> holdings = new HashMap<>();
    double balance = 10000;
    void buyStock(Stock stock, int qty) {
        double cost = stock.price * qty;
        if (cost > balance) {
            System.out.println("Not enough balance.");
            return;
        }
        holdings.put(stock.symbol, holdings.getOrDefault(stock.symbol, 0) + qty);
        balance -= cost;
        System.out.println("Bought " + qty + " shares of " + stock.symbol);
    }

    void sellStock(Stock stock, int qty) {
        int owned = holdings.getOrDefault(stock.symbol, 0);
        if (qty > owned) {
            System.out.println("Not enough shares.");
            return;
        }
        holdings.put(stock.symbol, owned - qty);
        balance += stock.price * qty;
        System.out.println("Sold " + qty + " shares of " + stock.symbol);
    }

    void showPortfolio(Map<String, Stock> market) {
        System.out.println("Portfolio:");
        for (String s : holdings.keySet()) {
            int qty = holdings.get(s);
            double value = qty * market.get(s).price;
            System.out.println(s + " | Qty: " + qty + " | Value: " + value);
        }
        System.out.println("Balance: " + balance);
    }
}

public class StockTradingPlatform {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Stock> market = new HashMap<>();
        market.put("AAPL", new Stock("AAPL", 150));
        market.put("GOOG", new Stock("GOOG", 2800));
        market.put("TSLA", new Stock("TSLA", 700));

        Portfolio portfolio = new Portfolio();

        while (true) {
            System.out.println("\n1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                market.values().forEach(s ->
                        System.out.println(s.symbol + " : $" + s.price)
                );

            } else if (choice == 2) {
                System.out.print("Enter stock symbol: ");
                String sym = sc.next().toUpperCase();
                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();
                portfolio.buyStock(market.get(sym), qty);

            } else if (choice == 3) {
                System.out.print("Enter stock symbol: ");
                String sym = sc.next().toUpperCase();
                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();
                portfolio.sellStock(market.get(sym), qty);

            } else if (choice == 4) {
                portfolio.showPortfolio(market);

            } else {
                System.out.println("Exiting...");
                break;
            }
        }
        sc.close();
    }
}
