// Name: Emmanuella Esinam Tegah 
// Student ID: 22445170 
// Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet amaWallet = new MoMoWallet("Ama Mensah", "0244123567", "1234");
        MoMoWallet kojoWallet = new MoMoWallet("Kojo Mensah", "0201111111", "4321");

        // 1. Valid deposit
        boolean ok = amaWallet.deposit(6000.00);
        System.out.println("Valid deposit (6000.00): " + ok);

        // 2. Invalid deposit
        ok = amaWallet.deposit(-50.00);
        System.out.println("Invalid deposit (-50.00): " + ok);

        // 3. Withdrawal with wrong PIN
        ok = amaWallet.withdraw(200.00, "9999");
        System.out.println("Wrong PIN withdrawal (200.00): " + ok);

        // 4. Successful withdrawal
        ok = amaWallet.withdraw(2500.00, "1234");
        System.out.println("Valid withdrawal (2500.00): " + ok);

        // 5. Transfer between wallets (counts toward daily limit)
        ok = amaWallet.transfer(kojoWallet, 1500.00, "1234");
        System.out.println("Transfer Ama -> Kojo (1500.00): " + ok);

        // 6. Withdrawal larger than balance
        ok = amaWallet.withdraw(5000.00, "1234");
        System.out.println("Over-balance withdrawal (5000.00): " + ok);

        // 7. Withdrawal that breaks daily limit (2500 + 1500 = 4000 used; 1500 pushes over 5000)
        ok = amaWallet.withdraw(1500.00, "1234");
        System.out.println("Over daily-limit withdrawal (1500.00): " + ok);

        // 8. PIN change
        ok = amaWallet.changePin("1234", "5678");
        System.out.println("PIN change (1234 -> 5678): " + ok);

        // Confirm new PIN works on a small withdrawal
        ok = amaWallet.withdraw(100.00, "5678");
        System.out.println("Withdraw with new PIN (100.00): " + ok);

        // 9. Invalid phone number caught by constructor
        try {
            new MoMoWallet("Invalid User", "12345", "1111");
            System.out.println("ERROR: Invalid phone number was not caught");
        } catch (IllegalArgumentException ex) {
            System.out.println("Caught invalid phone number: " + ex.getMessage());
        }

        // Final wallet states
        System.out.println("--- Final Wallets ---");
        System.out.println(amaWallet);
        System.out.println(kojoWallet);
    }
}