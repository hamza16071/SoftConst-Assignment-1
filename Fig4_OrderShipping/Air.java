public class Air implements Shipping {
    @Override
    public double getCost(Order order) {
        // Air is more expensive: $5 per kilogram, minimum $25
        return Math.max(25, order.getTotalWeight() * 5);
    }

    @Override
    public String getDate(Order order) {
        return "1-2 business days";
    }
}
