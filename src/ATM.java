import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ATM {

    Connection con;

    // Constructor
    public ATM() {
        con = DBConnection.getConnection();
        if (con == null) {
            System.out.println("Database connection failed");
        }
    }

    // PIN verification
    public boolean verifyPin(int enteredPin) {
        try {
            String sql = "SELECT * FROM account WHERE id = ? AND pin = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 1);              // account id fixed
            ps.setInt(2, enteredPin);     // user entered pin

            ResultSet rs = ps.executeQuery();
            return rs.next();             // true if record found

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Deposit money
    public void deposit(int amount) {
        try {
            String sql = "UPDATE account SET balance = balance + ? WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, amount);
            ps.setInt(2, 1);

            ps.executeUpdate();
            System.out.println("Deposit Successful");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Withdraw money
    public void withdraw(int amount) {
        try {
            int balance = getBalance();   // method call

            if (amount > balance) {
                System.out.println("Insufficient Balance");
                return;
            }

            String sql = "UPDATE account SET balance = balance - ? WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, amount);
            ps.setInt(2, 1);

            ps.executeUpdate();
            System.out.println("Withdraw Successful");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Get balance
    public int getBalance() {
        try {
            String sql = "SELECT balance FROM account WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 1);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("balance");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
