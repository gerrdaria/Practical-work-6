public class TrainCostStrategy implements ICostCalculationStrategy {

    public double calculateCost(TripRequest request) {

        double cost = request.getDistance() * 15;

        if (request.getServiceClass() == ServiceClass.BUSINESS) {
            cost = cost + 50;
        }

        if (request.getDiscountType() == DiscountType.CHILD) {
            cost = cost - 20;
        } else if (request.getDiscountType() == DiscountType.SENIOR) {
            cost = cost - 10;
        }

        cost = cost * request.getPassengers();
        return cost;
    }
}