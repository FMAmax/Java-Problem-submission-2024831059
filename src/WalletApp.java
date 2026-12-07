class WalletClass{
    public static int counter=1;
    private final int id;
    private double balance;

    WalletClass(){
        this.id=counter++;
        balance =0.0;
    }
    WalletClass(double balance){
        this.id=counter++;
        this.balance = balance;

    }
    public double getBalance(){
        return this.balance;
    }
    public int getID(){
        return this.id;
    }
}
public class WalletApp {
    public static void main(String[] args){
        WalletClass wallet1 = new WalletClass();
        WalletClass wallet2 = new WalletClass(100);

        System.out.println("Current balance for ID " + wallet1.getID() + " : " + wallet1.getBalance());
        System.out.println("Current balance for ID "  + wallet2.getID() + " : " + wallet2.getBalance());
    }
}
