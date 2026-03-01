public class PlaneCostStrategy implements ICostCalculationStrategy {

    public double calculateCost(TripRequest request) {

        double cost = request.getDistance() * 30;

        
        if (request.getServiceClass() == ServiceClass.BUSINESS) {
            cost = cost + 100;
        }

        
        if (request.getDiscountType() == DiscountType.CHILD) {
            cost = cost - 50;
        } else if (request.getDiscountType() == DiscountType.SENIOR) {
            cost = cost - 30;
        }

        
        cost = cost * request.getPassengers();

        return cost;
    }
}