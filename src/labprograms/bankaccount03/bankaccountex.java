package labprograms.bankaccount03;

class bankaccount {
    private double balance;

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("negative balance not allowed");
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class bankaccountex {
    public static void main(String[] args) {
        bankaccount b1 = new bankaccount();
        //setting vaild balance
        b1.setBalance(5000);
        System.out.println("Balance:" + b1.getBalance());

        //trying to set negative balance
        b1.setBalance(-2000);
        //balance should remain unchanged
        System.out.println("balance" + b1.getBalance());



    }
}