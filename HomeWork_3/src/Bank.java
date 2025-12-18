public class Bank {

    private int account1;
    private int account2;

    public Bank(int initialBalance) {
        this.account1 = initialBalance;
        this.account2 = initialBalance;
    }

    // КРИТИЧНА СЕКЦІЯ
    public synchronized void transfer() throws InterruptedException {
        int amount = (int) (Math.random() * 500);

        if (account1 >= amount) {
            account1 -= amount;
            Thread.sleep(10);
            account2 += amount;
        } else {
            account1 += amount;
            Thread.sleep(10);
            account2 -= amount;
        }

        printState();
    }

    private void printState() {
        System.out.println(
                "Account #1: " + account1 +
                        "\tAccount #2: " + account2 +
                        "\tTotal balance: " + getTotalBalance()
        );
    }

    public int getTotalBalance() {
        return account1 + account2;
    }
}