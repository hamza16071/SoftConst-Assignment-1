public class Main {
    public static void main(String[] args) {
        System.out.println("--- Fig4: Order Shipping Demo ---");
        Order smallOrder = new Order(50, 3); // total $50, 3kg
        smallOrder.setShipping(new Ground());
        System.out.println("Small order ground shipping cost: $" + smallOrder.getShippingCost() + ", ETA: " + smallOrder.getShippingDate());

        Order bigOrder = new Order(200, 20);
        bigOrder.setShipping(new Ground());
        System.out.println("Big order ground shipping cost: $" + bigOrder.getShippingCost() + ", ETA: " + bigOrder.getShippingDate());

        Order expressOrder = new Order(80, 2);
        expressOrder.setShipping(new Air());
        System.out.println("Express order air shipping cost: $" + expressOrder.getShippingCost() + ", ETA: " + expressOrder.getShippingDate());
    }
}
