public class Travel {

    public static void main(String[] args) {

        TripRequest request = new TripRequest(100, 2, ServiceClass.BUSINESS, DiscountType.CHILD);

        TravelBookingContext context = new TravelBookingContext();

        context.setStrategy(new PlaneCostStrategy());
        System.out.println("Plane: " + context.calculate(request));

        context.setStrategy(new TrainCostStrategy());
        System.out.println("Train: " + context.calculate(request));

        context.setStrategy(new BusCostStrategy());
        System.out.println("Bus: " + context.calculate(request));
    }
}