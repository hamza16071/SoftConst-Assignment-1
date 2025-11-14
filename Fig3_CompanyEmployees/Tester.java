public class Tester implements Employee {
    private final String name;
    public Tester(String name) { this.name = name; }
    @Override
    public void doWork() { System.out.println(name + " (Tester) is testing the application."); }
    @Override
    public String getRole() { return "Tester"; }
}
