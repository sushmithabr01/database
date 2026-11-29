import java.sql.*;

public class BankAccountDAO {

    public void insertAccount(BankAccount account, String type) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, account.getAccountId());
            ps.setString(2, account.getCustomerName());
            ps.setString(3, type);
            ps.setDouble(4, account.getBalance());

            ps.executeUpdate();

            System.out.println("Account Created Successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public BankAccount getAccountById(int id) {

        BankAccount account = null;

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM bank_accounts WHERE accountId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String type = rs.getString("accountType");

                if (type.equalsIgnoreCase("Savings")) {

                    account = new SavingsAccount(
                        rs.getInt("accountId"),
                        rs.getString("customerName"),
                        rs.getDouble("balance")
                    );

                } else if (type.equalsIgnoreCase("Current")) {

                    account = new CurrentAccount(
                        rs.getInt("accountId"),
                        rs.getString("customerName"),
                        rs.getDouble("balance")
                    );
                }
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        return account;
    }

    public void deposit(int id, double amount) {

        if (amount <= 0) {
            System.out.println("Enter a valid deposit amount");
            return;
        }

        BankAccount account = getAccountById(id);

        if (account != null) {

            double newBalance = account.getBalance() + amount;

            updateBalance(id, newBalance);

            System.out.println("Amount Deposited Successfully");
            System.out.println("New Balance: " + newBalance);

        } else {
            System.out.println("Account Not Found");
        }
    }

    public void withdraw(int id, double amount) {

        if (amount <= 0) {
            System.out.println("Enter a valid withdrawal amount");
            return;
        }

        BankAccount account = getAccountById(id);

        if (account != null) {

            if (account.getBalance() >= amount) {

                double newBalance = account.getBalance() - amount;

                updateBalance(id, newBalance);

                System.out.println("Amount Withdrawn Successfully");
                System.out.println("New Balance: " + newBalance);

            } else {
                System.out.println("Insufficient Balance");
            }

        } else {
            System.out.println("Account Not Found");
        }
    }

    public void updateBalance(int id, double balance) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE bank_accounts SET balance = ? WHERE accountId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, balance);
            ps.setInt(2, id);

            ps.executeUpdate();

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}