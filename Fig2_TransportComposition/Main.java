public class Main {
    public static void main(String[] args) {
        System.out.println("--- Fig2: Transport Composition Demo ---");
        Transport truck = new Transport(new CombustionEngine(), new Human("Ali"));
        truck.deliver("Warehouse 12", "Spare Parts");

        Transport drone = new Transport(new ElectricEngine(), new Robot());
        drone.deliver("Sector 7G", "Medical Kit");
    }
}
