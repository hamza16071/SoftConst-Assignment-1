public class Order {
    private final double total;
    private final double totalWeight;
    private Shipping shipping;

    public Order(double total, double totalWeight) {
        this.total = total;
        this.totalWeight = totalWeight;
    }

    public double getTotal() { return total; }
    public double getTotalWeight() { return totalWeight; }

    public void setShipping(Shipping shipping) { this.shipping = shipping; }

    public double getShippingCost() {
        if (shipping == null) throw new IllegalStateException("Shipping method not set");
        return shipping.getCost(this);
    }

    public String getShippingDate() {
        if (shipping == null) throw new IllegalStateException("Shipping method not set");
        return shipping.getDate(this);
    }
}
