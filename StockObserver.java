

public class StockObserver implements Observer {

    private String name;
    private double lastPrice = -1; //Flag as no previous price

    public StockObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(String symbol, double price) {

        if (lastPrice == -1) {
            System.out.println("  First update. No previous price to compare.");
        } 
        else if (price > lastPrice) {
            System.out.printf("  Price went UP from $%.2f to $%.2f%n",
                lastPrice, price);
        } 
        else if (price < lastPrice) {
            System.out.printf("  Price went DOWN from $%.2f to $%.2f%n",
                lastPrice, price);
        } 
        else {
            System.out.println("  The price did NOT change.");
        }

        lastPrice = price;
    }
}
