public class bankDemo {
    public static void main(String[] args) {
        Bankaccount account1 = new Bankaccount("Alice", "01", 8.5, 5000, 1000);
        Bankaccount account2 = new Bankaccount("Bob", "02", 1072, 200, 1000);
        Bankaccount account3 = new Bankaccount("Boy", "03", 721511, 100000, 50000);

        account1.displayInfo();
        account2.displayInfo();
        account3.displayInfo();
    }
} 