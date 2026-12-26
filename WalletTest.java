//Dominic Kwabena Afum-Asifu
//22457515
//Q1

public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234"
        );

        MoMoWallet wallet2 = new MoMoWallet(
                "John Smith", "0559876543", "5678"
        );

        System.out.println("===== MOBILE MONEY WALLET TEST =====");

        // 1. Valid deposit
        System.out.println("\n1. Valid Deposit:");
        System.out.println(wallet1.deposit(6000));

        // 2. Invalid deposit
        System.out.println("\n2. Invalid Deposit:");
        System.out.println(wallet1.deposit(-500));

        // 3. Withdrawal with wrong PIN
        System.out.println("\n3. Withdrawal with Wrong PIN:");
        System.out.println(wallet1.withdraw(500, "9999"));

        // 4. Successful withdrawal
        System.out.println("\n4. Successful Withdrawal:");
        System.out.println(wallet1.withdraw(1000, "1234"));

        // 5. Transfer between wallets
        System.out.println("\n5. Transfer:");
        System.out.println(wallet1.transfer(wallet2, 500, "1234"));

        // 6. Withdrawal larger than balance
        System.out.println("\n6. Withdrawal Larger Than Balance:");
        System.out.println(wallet1.withdraw(7000, "1234"));

        // 7. Withdrawal exceeding daily limit
        System.out.println("\n7. Withdrawal Exceeding Daily Limit:");
        System.out.println(wallet1.withdraw(4000, "1234"));

        // 8. Change PIN
        System.out.println("\n8. Change PIN:");
        System.out.println(wallet1.changePin("1234", "4321"));

        // Test withdrawal using new PIN
        System.out.println("\nTesting New PIN:");
        System.out.println(wallet1.withdraw(100, "4321"));

        // 9. Invalid phone number
        System.out.println("\n9. Invalid Phone Number:");

        try {
            MoMoWallet wallet3 = new MoMoWallet(
                    "Peter", "123456", "1234"
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }

        // Display final wallet information
        System.out.println("\n===== FINAL WALLET DETAILS =====");

        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("\nWallet 1 Transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Wallet 2 Transactions: "
                + wallet2.getTransactionCount());
    }
}
