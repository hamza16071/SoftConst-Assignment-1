public abstract class Company {
    public void createSoftware() {
        System.out.println("Company: starting software creation process...");
        for (Employee e : getEmployees()) {
            e.doWork();
        }
        System.out.println("Company: software creation finished.\n");
    }

    // Concrete subclasses decide which employees they have
    protected abstract Employee[] getEmployees();
}
