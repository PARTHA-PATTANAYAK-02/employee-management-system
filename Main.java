import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);

    static int getIntInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    public static void main(String[] args) {
        System.out.print("Enter DB Password: ");
        String pass = sc.nextLine();
        DBConnection.setPassword(pass);
        while (true) {
            System.out.println("\n1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Search Employee");
            System.out.println("6. Exit");

            int choice = getIntInput("Enter choice: ");

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewEmployees();
                    break;
                case 3:
                    updateEmployee();
                    break;
                case 4:
                    deleteEmployee();
                    break;
                case 5:
                    searchEmployee();
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    static void addEmployee() {
        try {
            Connection con = DBConnection.getConnection();

            int id = getIntInput("Enter ID: ");

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            double salary;
            while (true) {
                try {
                    System.out.print("Enter salary: ");
                    salary = Double.parseDouble(sc.nextLine());
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid salary! Enter numeric value.");
                }
            }

            String query = "INSERT INTO employees VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, salary);

            ps.executeUpdate();
            System.out.println("Employee Added to DB!");

            con.close();
        } catch (java.sql.SQLIntegrityConstraintViolationException e) {
            System.out.println("Error: Employee ID already exists!");
        } catch (Exception e) {
            System.out.println("Something went wrong!");
        }
    }

    static void viewEmployees() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM employees";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt(1) +
                        ", Name: " + rs.getString(2) +
                        ", Salary: " + rs.getDouble(3));
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void updateEmployee() {
        try {
            Connection con = DBConnection.getConnection();

            int id = getIntInput("Enter ID: ");

            String checkQuery = "SELECT * FROM employees WHERE id=?";
            PreparedStatement checkPs = con.prepareStatement(checkQuery);
            checkPs.setInt(1, id);

            ResultSet rs = checkPs.executeQuery();

            if (!rs.next()) {
                System.out.println("Employee not found!");
                con.close();
                return;
            }

            System.out.print("Enter new name: ");
            String name = sc.nextLine();

            double salary;
            while (true) {
                try {
                    System.out.print("Enter new salary: ");
                    salary = Double.parseDouble(sc.nextLine());
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid salary! Enter numeric value.");
                }
            }

            String query = "UPDATE employees SET name=?, salary=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setDouble(2, salary);
            ps.setInt(3, id);

            ps.executeUpdate();
            System.out.println("Employee Updated!");

            con.close();

        } catch (Exception e) {
            System.out.println("Something went wrong!");
        }
    }

    static void deleteEmployee() {
        try {
            Connection con = DBConnection.getConnection();

            int id = getIntInput("Enter ID: ");

            String query = "DELETE FROM employees WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Deleted!");
            else
                System.out.println("Not found");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void searchEmployee() {
        try {
            Connection con = DBConnection.getConnection();

            int id = getIntInput("Enter ID: ");

            String query = "SELECT * FROM employees WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                        ", Name: " + rs.getString("name") +
                        ", Salary: " + rs.getDouble("salary"));
            } else {
                System.out.println("Not found");
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}