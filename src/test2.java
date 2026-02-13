public class test2 {
    public static void main(String[] args) {

        account2 a1 = new account2(123, 100);
        account2 a2 = new account2(888);

        a1.display();
        a2.display();

        a2.setBalance(2000);

        a1.display();
        a2.display();

        a1.deposit(500);

        a1.display();
        a2.display();

        a1.withdraw(200);

        a1.display();
        a2.display();

        a2.withdraw(3000);

        a1.display();
        a2.display();

    }
}


