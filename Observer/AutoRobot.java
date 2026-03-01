public class AutoRobot implements IObserver {

    private double targetPrice;

    public AutoRobot(double targetPrice) {
        this.targetPrice = targetPrice;
    }

    @Override
    public void update(String stock, double price) {

        if (price < targetPrice) {
            System.out.println("Robot buys " + stock + " at " + price);
        } else {
            System.out.println("Robot waits. " + stock + " = " + price);
        }
    }
}