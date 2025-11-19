import java.util.*;

public class StockMarketDriver {
    public static void main(String[] args) {
        Stock amazon = new Stock("AMZN", 222.63);
        Stock nvidia = new Stock("NVDA", 181.30);

        StockObserver traderA = new StockObserver("Trader A");
        StockObserver traderB = new StockObserver("Trader B");

        amazon.addObserver(traderA);
        nvidia.addObserver(traderB);

        System.out.println("\nTrader A: Amazon Stock");
        generateStockMarket(amazon);

        System.out.println("\nTrader B: Nvidia Stock");
        generateStockMarket(nvidia);
    }

    public static void generateStockMarket(Stock stock) {
        Random random = new Random();
        double currentPrice = stock.getPrice();

        System.out.printf("Starting Price: $%.2f%n%n", currentPrice);

        for (int i = 1; i <= 5; i++) {
            int firstDigit = random.nextInt(10);            
            double amount = random.nextDouble() * 7;
            double change = 0;

            // Random number even = pos # | odd = neg #
            if (firstDigit %2 == 0){
                change = amount;
            } else{ change = -amount; }
            
            double newPrice = currentPrice + change;

            System.out.println("Day " + i + ":");
            System.out.printf("  New Price: $%.2f%n", newPrice);

            stock.setPrice(newPrice); 

            currentPrice = newPrice;
            System.out.println();
        }
    }
}
