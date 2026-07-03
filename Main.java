public class Main {
    public static void main(String[] args) {
        System.out.println("===== Community Bank - Account Module Demo =====\n");

        Customer c = new Customer("Ratag Ahmed");

        SavingsAccount savings = new SavingsAccount("SA001", 1000.0, 5.0);
        CurrentAccount current = new CurrentAccount("CA001", 500.0, 200.0);

        c.addAccount(savings);
        c.addAccount(current);

        System.out.println("Customer: " + c.getName());
        System.out.println("-- Initial statements --");
        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());

        // Deposit test
        savings.deposit(200);
        System.out.println("\n-- After depositing 200 into savings --");
        System.out.println(savings.generateStatement());

        // SavingsAccount withdraw rule: cannot go below zero
        System.out.println("\n-- Savings withdraw tests --");
        boolean ok1 = savings.withdraw(500);
        System.out.println("Withdraw 500 from savings (bal=1200): success = " + ok1);
        System.out.println(savings.generateStatement());

        boolean ok2 = savings.withdraw(10000);
        System.out.println("Withdraw 10000 from savings (should fail, would go negative): success = " + ok2);
        System.out.println(savings.generateStatement());

        // addInterest test
        savings.addInterest();
        System.out.println("\n-- After adding 5% interest to savings --");
        System.out.println(savings.generateStatement());

        // CurrentAccount withdraw rule: can go negative up to overdraft limit
        System.out.println("\n-- Current account withdraw tests --");
        boolean ok3 = current.withdraw(600);
        System.out.println("Withdraw 600 from current (bal=500, overdraft=200): success = " + ok3);
        System.out.println(current.generateStatement());

        boolean ok4 = current.withdraw(500);
        System.out.println("Withdraw further 500 (would exceed overdraft): success = " + ok4);
        System.out.println(current.generateStatement());

        // totalWorth test
        System.out.println("\n-- Customer total worth --");
        System.out.println(c.getName() + "'s total worth: " + c.totalWorth());

        System.out.println("\n===== End of Demo =====");
    }
}
