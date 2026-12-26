// Michael Asante
// Student ID: 22479834
// Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        try {
            MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
            MoMoWallet kwame = new MoMoWallet("Kwame Owusu", "0209876543", "5678");

            System.out.println("--- Deposit tests ---");
            System.out.println("Valid deposit: " + ama.deposit(2000));
            System.out.println("Zero deposit: " + ama.deposit(0));
            System.out.println("Negative deposit: " + ama.deposit(-100));

            System.out.println("\n--- Withdraw tests ---");
            System.out.println("Wrong PIN: " + ama.withdraw(500, "0000"));
            System.out.println("Correct PIN: " + ama.withdraw(500, "1234"));

            System.out.println("\n--- Transfer ---");
            System.out.println("Transfer to Kwame: " + ama.transfer(kwame, 300, "1234"));

            System.out.println("\n--- Other checks ---");
            System.out.println("More than balance: " + ama.withdraw(2000, "1234"));
            System.out.println("Would break daily limit: " + ama.withdraw(4600, "1234"));

            System.out.println("\n--- Change PIN ---");
            System.out.println("PIN change success: " + ama.changePin("1234", "9999"));
            System.out.println("Old PIN now fails: " + ama.withdraw(100, "1234"));
            System.out.println("New PIN works: " + ama.withdraw(100, "9999"));

            System.out.println("\n--- Final balances ---");
            System.out.println(ama);
            System.out.println(kwame);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // test invalid phone number
        try {
            new MoMoWallet("Bad User", "123456789", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }}}