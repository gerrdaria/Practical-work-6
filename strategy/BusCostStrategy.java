public class BusCostStrategy implements ICostCalculationStrategy {

    public double calculateCost(TripRequest request) {

        double cost = request.getDistance() * 10;

        if (request.getServiceClass() == ServiceClass.BUSINESS) {
            cost = cost + 30;
        }

        if (request.getDiscountType() == DiscountType.CHILD) {
            cost = cost - 10;
        } else if (request.getDiscountType() == DiscountType.SENIOR) {
            cost = cost - 5;
        }

        cost = cost * request.getPassengers();
        return cost;
    }
}