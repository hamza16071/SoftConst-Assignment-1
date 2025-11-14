public class Human implements Driver {
    private final String name;
    public Human(String name) { this.name = name; }
    @Override
    public void navigate(String destination) {
        System.out.println(name + " is driving to " + destination + ".");
    }
}
