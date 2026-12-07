class Wallet_class{
    private double balance =0;
    public double deposit(double amount){
        this.balance +=amount;
        System.out.println("Current balance after deposit " + this.balance);
        return this.balance;
    }
    public double withdraw(double amount){
        this.balance -=amount;
        System.out.println("Current balance after withdraw " + this.balance);
        return this.balance;
    }
}
public class wallet {
    public static void main(String[] args){
        Wallet_class wallet1=new Wallet_class();
        wallet1.deposit(200);
        wallet1.withdraw(100);
    }
}
