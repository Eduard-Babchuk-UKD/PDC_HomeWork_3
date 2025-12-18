public class Main {
    public static void main(String[] args) {

        Bank bank = new Bank(1000);

        Thread t1 = new TransferThread(bank);
        Thread t2 = new TransferThread(bank);

        t1.start();
        t2.start();
    }
}