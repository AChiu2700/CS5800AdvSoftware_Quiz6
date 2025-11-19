import java.util.*;

public class Stock {
    private String symbol;
    private double price;

    private List<Observer> observers = new ArrayList<Observer>();

    public Stock(String symbol, double initialPrice){
        this.symbol = symbol;
        this.price = initialPrice;
    }

    public void addObserver( Observer observer){
        observers.add(observer);
    }

    public void setPrice(double newPrice){
        this.price = newPrice;
        for (Observer observer : observers){
            observer.update(symbol,price);
        }
    }

    public double getPrice() {
        return price;
    }
}
