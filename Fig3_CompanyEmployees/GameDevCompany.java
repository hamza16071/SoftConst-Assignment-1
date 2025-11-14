public class GameDevCompany extends Company {
    @Override
    protected Employee[] getEmployees() {
        return new Employee[] {
            new Designer("Sara"),
            new Programmer("Bilal"),
            new Tester("Zara")
        };
    }
}
