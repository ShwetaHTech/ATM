import java.util.Scanner;

public class ATMMain {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            ATM atm = new ATM();

            boolean authenticated = false;
            int attempts = 0;

            while (!authenticated) {

                System.out.print("Enter ATM PIN: ");
                int pin = sc.nextInt();

                if (atm.verifyPin(pin)) {
                    System.out.println("✅ PIN Verified Successfully");
                    authenticated = true;
                } else {
                    attempts++;
                    System.out.println("❌ Wrong PIN");

                    if (attempts == 3) {
                        System.out.println("🚫 Card Blocked!");
                        return;
                    }
                }
            }

            while (true) {

                System.out.println("\n1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Check Balance");
                System.out.println("4. Exit");

                System.out.print("Choice: ");
                int ch = sc.nextInt();

                switch (ch) {
                    case 1:
                        System.out.print("Amount: ");
                        atm.deposit(sc.nextInt());
                        break;

                    case 2:
                        System.out.print("Amount: ");
                        atm.withdraw(sc.nextInt());
                        break;

                    case 3:
                        System.out.println("Balance: "  +atm.getBalance());
                        break;

                    case 4:
                        System.out.println("Thank You 🙏");
                        return;

                    default:
                        System.out.println("Invalid Choice");
                }
            }
        }
    }


