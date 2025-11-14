public class OutsourcingCompany extends Company {
    @Override
    protected Employee[] getEmployees() {
        return new Employee[] {
            new Programmer("Usman"),
            new Programmer("Fatima"),
            new Tester("Ahmed")
        };
    }
}
