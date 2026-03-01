public class Stock {

    public static void main(String[] args) {

        StockExchange exchange = new StockExchange();

        Trader trader1 = new Trader("Alice");
        Trader trader2 = new Trader("Bob");

        AutoRobot robot = new AutoRobot(90);

        
        exchange.subscribe("AAPL", trader1);
        exchange.subscribe("AAPL", robot);
        exchange.subscribe("GOOG", trader2);

        
        exchange.setStockPrice("AAPL", 100);
        exchange.setStockPrice("AAPL", 80);
        exchange.setStockPrice("GOOG", 200);
    }
}