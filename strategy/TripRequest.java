public class TripRequest {

    private double distance;
    private int passengers;
    private ServiceClass serviceClass;
    private DiscountType discountType;

    public TripRequest(double distance, int passengers,
                       ServiceClass serviceClass,
                       DiscountType discountType) {

        this.distance = distance;
        this.passengers = passengers;
        this.serviceClass = serviceClass;
        this.discountType = discountType;
    }

    public double getDistance() { return distance; }
    public int getPassengers() { return passengers; }
    public ServiceClass getServiceClass() { return serviceClass; }
    public DiscountType getDiscountType() { return discountType; }
}