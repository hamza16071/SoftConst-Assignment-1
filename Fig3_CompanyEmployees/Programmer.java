public class Programmer implements Employee {
    private final String name;
    public Programmer(String name) { this.name = name; }
    @Override
    public void doWork() { System.out.println(name + " (Programmer) is writing code."); }
    @Override
    public String getRole() { return "Programmer"; }
}
