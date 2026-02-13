
public class test {
    public static void main(String[] args) {

        account a1 = new account(100);
        account a2 = new account();

        a1.display();
        a2.display();

        a2.setBalance(2000);

        a1.display();
        a2.display();

        a1.deposit(500);

        a1.display();
        a2.display();

        a2.withdraw(200);

        a1.display();
        a2.display();

        account.setCount(20);

        account a3 = new account();
        account a4 = new account(700);

        a1.display();
        a2.display();
        a3.display();
        a4.display();

    }
}


