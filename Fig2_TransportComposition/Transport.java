public class Transport {
    private final Engine engine;
    private final Driver driver;

    public Transport(Engine engine, Driver driver) {
        this.engine = engine;
        this.driver = driver;
    }

    public void deliver(String destination, String cargo) {
        System.out.println("Preparing delivery of '" + cargo + "' to " + destination);
        engine.move();
        driver.navigate(destination);
        System.out.println("Delivered '" + cargo + "' to " + destination + "\n");
    }
}
