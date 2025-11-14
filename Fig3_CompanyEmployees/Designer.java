public class Designer implements Employee {
    private final String name;
    public Designer(String name) { this.name = name; }
    @Override
    public void doWork() { System.out.println(name + " (Designer) is creating UI/UX designs."); }
    @Override
    public String getRole() { return "Designer"; }
}
