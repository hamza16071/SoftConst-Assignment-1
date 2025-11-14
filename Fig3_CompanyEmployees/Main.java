public class Main {
    public static void main(String[] args) {
        System.out.println("--- Fig3: Company & Employees Demo ---");
        Company gameDev = new GameDevCompany();
        gameDev.createSoftware();

        Company outsourcing = new OutsourcingCompany();
        outsourcing.createSoftware();
    }
}
