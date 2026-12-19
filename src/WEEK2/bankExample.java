package WEEK2;

class bank {
    int amount;

    void deposit(int a) {
        this.amount = a;
    }

    void checkbalence() {
        System.out.println();
    }

    void withdrawal(int a) {
        if (amount >= a) {
            amount -= 500;
        }
    }
}
public class bankExample {
    public static void main(String[] args) {
        bank obj =new bank();
        obj.deposit(1000);
        obj.withdrawal(500);
        obj.checkbalence();
    }
}
