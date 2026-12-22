public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        System.out.println("Valid deposit: " + ama.deposit(7000));
        System.out.println("Invalid deposit: " + ama.deposit(0));
        System.out.println("Withdrawal with wrong PIN: " + ama.withdraw(500, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer to Kwame: " + ama.transfer(kwame, 1000, "1234"));

        // Ama's balance is GHS 5,500 at this point, so GHS 6,000 exceeds it.
        System.out.println("Withdrawal larger than balance: " + ama.withdraw(6000, "1234"));

        // GHS 500 + GHS 1,000 have already been withdrawn/transferred today.
        // GHS 4,000 is within the balance, but would make daily withdrawals GHS 5,500.
        System.out.println("Withdrawal breaking daily limit: " + ama.withdraw(4000, "1234"));

        System.out.println("PIN change: " + ama.changePin("1234", "2468"));
        System.out.println("Withdrawal using new PIN: " + ama.withdraw(500, "2468"));

        try {
            new MoMoWallet("Invalid User", "1234567890", "1111");
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid phone caught: " + ex.getMessage());
        }

        System.out.println("\nWallets at the end:");
        System.out.println(ama);
        System.out.println(kwame);
    }
}
