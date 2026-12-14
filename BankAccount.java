 class BankAccount {
     private int accountNo;
    private String holder;
    private double balance;
    BankAccount(int no, String name, double openingBalance) {
        accountNo=no; holder=name; balance=openingBalance;
    }
    void deposit(double amount) {
        if (amount>0) balance+=amount;
        else System.out.println("Invalid amount");
    }
    void withdraw(double amount) {
        if (amount<=0) System.out.println("Invalid amount");
        else if (amount<=balance) balance-=amount;
        else System.out.println("Insufficient balance");
    }
    void display() {
        System.out.println(accountNo+" "+holder+" Balance: "+balance);
    }
}
 class Main {
    public static void main(String[] args) {
        BankAccount a=new BankAccount(1001,"Swaraj",2000);
        a.deposit(1000); a.withdraw(500); a.display();
    }
}
