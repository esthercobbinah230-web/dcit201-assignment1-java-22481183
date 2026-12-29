// Name: Esther Ewurama Cobbinah
// Student ID: 22481183
// Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Mensah", "0207654321", "5678");

        System.out.println("Invalid PIN constructor caught: " + catchesInvalidPin());
        System.out.println("Valid deposit: " + ama.deposit(10000.0));
        System.out.println("Invalid deposit: " + ama.deposit(-50.0));
        System.out.println("Withdrawal with wrong PIN: " + ama.withdraw(100.0, "9999"));
        System.out.println("Successful withdrawal: " + ama.withdraw(4000.0, "1234"));
        System.out.println("Transfer to Kojo: " + ama.transfer(kojo, 500.0, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 100.0, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 100.0, "1234"));
        System.out.println("Withdrawal larger than balance: " + ama.withdraw(6000.0, "1234"));
        System.out.println("Withdrawal exceeding daily limit: " + ama.withdraw(1000.0, "1234"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));
        System.out.println("Invalid PIN change: " + ama.changePin("4321", "12"));
        System.out.println("Invalid phone number caught: " + catchesInvalidPhone());
        System.out.println("Ama transaction count: " + ama.getTransactionCount());
        System.out.println("Kojo transaction count: " + kojo.getTransactionCount());
        System.out.println("Wallets at end:");
        System.out.println(ama);
        System.out.println(kojo);
    }

    private static boolean catchesInvalidPin() {
        try {
            MoMoWallet invalidWallet = new MoMoWallet("Invalid", "0241234567", "12");
            System.out.println(invalidWallet);
            return false;
        } catch (IllegalArgumentException exception) {
            return true;
        }
    }

    private static boolean catchesInvalidPhone() {
        try {
            MoMoWallet invalidWallet = new MoMoWallet("Invalid", "1234567890", "1111");
            System.out.println(invalidWallet);
            return false;
        } catch (IllegalArgumentException exception) {
            return true;
        }
    }
}