import java.util.*;

public class StockExchange implements ISubject {

    
    private Map<String, List<IObserver>> observers = new HashMap<>();

    private Map<String, Double> stockPrices = new HashMap<>();


    @Override
    public void subscribe(String stock, IObserver observer) {
        observers.putIfAbsent(stock, new ArrayList<>());
        observers.get(stock).add(observer);

        System.out.println("Observer subscribed to " + stock);
    }

    @Override
    public void unsubscribe(String stock, IObserver observer) {
        if (observers.containsKey(stock)) {
            observers.get(stock).remove(observer);
        }
    }

    @Override
    public void notifyObservers(String stock) {
        if (!observers.containsKey(stock)) return;

        double price = stockPrices.get(stock);

        for (IObserver obs : observers.get(stock)) {
            obs.update(stock, price);
        }
    }

    
    public void setStockPrice(String stock, double price) {
        stockPrices.put(stock, price);
        System.out.println("\nStock " + stock + " new price = " + price);

        notifyObservers(stock);
    }
}