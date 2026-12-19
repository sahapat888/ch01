public class Bankaccount {
    private String accountName;
    private String accountNumber;
    private double balance;
    private double amountdeposit;
    private double amountwithdraw;

    public Bankaccount(String accountName, String accountNumber, double balance, double amountdeposit, double amountwithdraw) {
        this.accountName = accountName;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.amountdeposit = amountdeposit;
        this.amountwithdraw = amountwithdraw;
    }

    // Method ฝาก-ถอนเงิน และเช็กยอด
    double deposit() { return balance + amountdeposit; }
    double withdraw() { return deposit() - amountwithdraw; }
    

    void displayInfo() {
        System.out.println("ชื่อบัญชี: " + accountName + " (เลขที่บัญชี: " + accountNumber + ")");
        System.out.println("ยอดเงินเดิม  " + balance);
        System.out.println("ฝากเงิน: " + amountdeposit +"  ---ยอดหลังฝาก---  "+ deposit());
        System.out.println("ถอนเงิน: " + amountwithdraw +"  ---ยอดหลังถอน---  "+ withdraw());
        System.out.println("ยอดเงิน: " + withdraw());
        System.out.println("---------------------");
    }
}