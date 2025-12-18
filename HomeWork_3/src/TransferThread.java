public class TransferThread extends Thread {

    private final Bank bank;

    public TransferThread(Bank bank) {
        this.bank = bank;
    }

    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            try {
                bank.transfer();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}