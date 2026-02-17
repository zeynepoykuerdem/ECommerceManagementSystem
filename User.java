package src;// User class have methods to login/logout,sign in, purchase product,
// adding products to the shopping card,shopping card creation/removal,credit card creation/removal
//controls also the user is whether Admin or not
//displays Admin and Customer menus
//displays username,mail and password
//deletes user and changes password.
import java.sql.*;
import java.util.ArrayList;

import java.util.Scanner;


public class User {
    String login(String username, String password) {

        String resultR=null;

        try {
            Connection connection;
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Customer",
                    "root", "Basak1447");


            //Checking if there is an account like that
            String sql = "SELECT COUNT(*) FROM customer WHERE UserName = '" + username + "' AND password = '" + password + "'";
            String isAdminsql = "SELECT isAdmin FROM Customer WHERE username = '" + username + "' AND password = '" + password + "'";
            Statement stmt = connection.createStatement();
            ResultSet resultSet = stmt.executeQuery(sql);

            //ResultSet resultSet1 = stmt.executeQuery(sql1);
            resultSet.next();
            int count = resultSet.getInt(1);
            //int numm = resultSet1.getInt(1);


            if (count == 1) {

                ResultSet isAdminResultSet = stmt.executeQuery(isAdminsql);
                isAdminResultSet.next();
                boolean isAdmin = isAdminResultSet.getBoolean("isAdmin");
                if (isAdmin == false) {
                    Customer customer = new Customer();

                    //System.out.println("Customer Login successful!");

                } else {
                    Admin admin = new Admin();

                  //  System.out.println("Admin Login successful!");

                }
                // System.out.println("isAdmin: " + isAdmin);
                isAdminResultSet.close();

                resultR="Login Successful";

            } else {
                //System.out.println("Invalid username or password.");
                resultR="Invalid username or password.";
            }


            resultSet.close();
            stmt.close();
            connection.close();

        } catch (Exception exception) {

            System.out.println(exception);
        }

        return resultR;

    }

    String signUp(String username, String password, String mail) {

        String resultR=null;

        try {
            Connection connection;
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Customer",
                    "root", "Basak1447");

            Statement statement;
            statement = connection.createStatement();

            String sqll = "insert into Customer (Username, email, password) VALUES ";


            Scanner scanner = new Scanner(System.in);


            //Checking if the username already exist
            String checkUserSql = String.format("SELECT * FROM Customer WHERE Username='%s'", username);
            ResultSet resultSet = statement.executeQuery(checkUserSql);

            if (resultSet.next()) {
                // Username already exists
                resultR="Username already exists!!";
                System.out.println("Username already exists!!");
                System.exit(1);

            } else {


                String sqlregister = sqll + String.format("('%s','%s', '%s')", username, mail, password);
                statement.executeUpdate(sqlregister);
                System.out.println("Succesfully created an account");
                resultR="Succesfully created an account";
            }


            resultSet.close();
            statement.close();
            connection.close();

        } catch (Exception exception) {

            System.out.println(exception);
        }

        return resultR;

    }

    static String logOut() {
        String msg="Logging Out";
        System.out.println(msg);
        System.exit(1);
        return msg;
    }

    boolean isAdmin(String username, String password) {
        boolean isAdmin = false;
        try {
            Connection connection;
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Customer",
                    "root", "Basak1447");


            //Checking if there is an account like that
            String sql = "SELECT COUNT(*) FROM customer WHERE UserName = '" + username + "' AND password = '" + password + "'";
            String isAdminsql = "SELECT isAdmin FROM Customer WHERE username = '" + username + "' AND password = '" + password + "'";
            Statement stmt = connection.createStatement();
            ResultSet resultSet = stmt.executeQuery(sql);

            //ResultSet resultSet1 = stmt.executeQuery(sql1);
            resultSet.next();
            int count = resultSet.getInt(1);
            //int numm = resultSet1.getInt(1);


            if (count == 1) {

                ResultSet isAdminResultSet = stmt.executeQuery(isAdminsql);
                isAdminResultSet.next();
                isAdmin = isAdminResultSet.getBoolean("isAdmin");
                isAdminResultSet.close();

            } else {
                System.out.println("Invalid username or password.");
            }


        } catch (SQLException throwables) {
            throwables.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return isAdmin;
    }

    public String add() {
        String resultR=null;
        try {
            Connection connection;
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Product",
                    "root", "Basak1447");

            Statement statement;
            statement = connection.createStatement();

            Scanner scanner = new Scanner(System.in);
            System.out.print("How many products do you want to add? ");
            int numProducts = scanner.nextInt();

            String sql = "insert into Product (ProductName, Model, Price) VALUES ";

            // Use a loop to create multiple insert statements based on user input
            for (int i = 0; i < numProducts; i++) {
                System.out.println("Enter details for Product " + (i + 1) + ":");
                System.out.print("Product name: ");
                String productName = scanner.next();
                System.out.print("Model: ");
                String model = scanner.next();
                System.out.print("Price: ");
                int price = Integer.parseInt(scanner.next());

                String sqlstatement = sql + String.format("('%s','%s', %s)", productName, model, price);
                statement.executeUpdate(sqlstatement);
                System.out.println("Product " + (i + 1) + " added to the database.");
                resultR=("Product added to the database.");
            }

            statement.close();
            connection.close();

        } catch (Exception exception) {

            System.out.println(exception);
        }

        return resultR;





    }


    public static String ShoppingCard(Product product, String userName) throws ClassNotFoundException, SQLException {

        // This is a customer method for add or remove the products.

        String resultR=null;

        Scanner scanner=new Scanner(System.in);
        product.getProduct();
        System.out.println("Please enter the name of the product ");
        System.out.println("that you want to add your shopping card.");
        String pName= scanner.nextLine();
        try {
            Connection connection;
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Product",
                    "root", "Basak1447");

            String tname="SELECT productName,Model,price FROM Product WHERE ProductName = '" + pName + "'";
            Statement stm= connection.prepareStatement(pName);
            ResultSet resultSet= stm.executeQuery(tname);

            while (resultSet.next()) {
                product.setProductName(resultSet.getString(1));
                product.setPrice(resultSet.getInt(3));
            }

            resultSet.close();
            stm.close();
            connection.close();

            try {
                Connection connection3;
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection3 = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/ShoppingCard",
                        "root", "Basak1447");

                Statement statement1;
                statement1 = connection3.createStatement();

                String sql = "insert into ShoppingCard (Name, Model, Price) VALUES ";
                String sqlstatement = sql + String.format("('%s','%s', %s)",userName,product.getProductName(),product.getPrice() );
                statement1.executeUpdate(sqlstatement);
                connection3.close();
                statement1.close();

                resultR="Product added in shoppingcard";


            }catch (Exception e){
                e.printStackTrace();
            }

        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Please enter 1 to go purchase page ");
        System.out.println("Please enter 2 to removed your shoppping card");
        int num=scanner.nextInt();
        if (num==1){
            purchaseMethod(userName);
            ShoppingCartRemoval(userName);
        }
        else if (num==2){
            ShoppingCartRemoval(userName);
        }

        return resultR;

    }


    public static double purchaseMethod(String username){ //here customer can pay his/her product.
        Scanner scanner=new Scanner(System.in);
        double totalPrice=0.0;
        try {
            Connection connection;
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ShoppingCard",
                    "root", "Basak1447");


            String sql = "SELECT Name,Model,Price FROM ShoppingCard WHERE Name = '" + username + "'";
            Statement stmt = connection.createStatement();
            ResultSet resultSet = stmt.executeQuery(sql);



            while (resultSet.next()){
                double price = resultSet.getDouble(3);
                totalPrice+=price;

            }
            displayPayment();
        }
        catch (Exception e){
            e.printStackTrace();
        }

        return totalPrice;


    }

    public static String ShoppingCartRemoval(String userN) { //here customer can delete his/her shoppingCard.
        String resultS = null;
        try {
            Connection connection;
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ShoppingCard",
                    "root", "Basak1447");

            String query = "DELETE FROM  ShoppingCard WHERE Name = '" + userN + "'";
            PreparedStatement statement = connection.prepareStatement(query);
            int rowsAffected = statement.executeUpdate(query);
            System.out.println("Rows affected: " + rowsAffected);
            resultS="Rows affected";
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        return resultS;
    }

    public static ArrayList<CreditCard> addingCreditCard(ArrayList<CreditCard> creditCards){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Please enter your credit card number:");
        int cNum= scanner.nextInt();
        scanner.nextLine();
        System.out.println("Please enter your credit card name:");
        String name=scanner.nextLine();



        CreditCard creditCard=new CreditCard(cNum,name);

        creditCards.add(creditCard);

        for (int i=0;i<creditCards.size();i++){
            System.out.println(creditCards.get(i).name + "-" + creditCards.get(i).number );
        }

        return creditCards;

    }


    public  static ArrayList<CreditCard> displayCreditCard(ArrayList<CreditCard> creditCards){
        for (int i=0;i<creditCards.size();i++){
            System.out.println(creditCards.get(i).name + "-" + creditCards.get(i).number );
        }
        return creditCards;
    }

    public static String deleteCreditCard(ArrayList<CreditCard> creditCards){
        String delete="Deleted";
        for (int i=0;i<creditCards.size();i++){
            creditCards.remove(i);

            System.out.println(delete);
        }
        return delete;
    }

    public static String displayPayment() throws InterruptedException {
        System.out.println("You are directed to the bank for payment.....");
        System.out.println("**********************************************");
        Thread.sleep(1000);
        System.out.println("**********************************************");
        System.out.println("Thanks for your payment.");
        Thread.sleep(1000);
        String msg="Thanks for your payment.";
        return msg;
    }


    static String DisplayAdminMenu(){
        String msg="Admin Menu";
        System.out.println("Please enter 1 for 'Display Product List'");
        System.out.println("Please enter 2 for 'Search Products'");
        System.out.println("Please enter 3 for 'Add a new Product'");
        System.out.println("Please enter 4 for 'Add a new Credit Card");
        System.out.println("Please enter 5 for 'Open User Profile Settings");
        System.out.println("Please enter 6 for 'Exit'");
        return msg;
    }

    static String DisplayCustomerMenu(){
        String msg="Customer Menu";
        System.out.println("Please enter 1 for 'Product's Information'");//if user is customer
        System.out.println("Please enter 2 for 'Search Products'");
        System.out.println("Please enter 3 for 'Adding to the ShoppingCard");
        System.out.println("Please enter 4 for 'Add a new Credit Card");
        System.out.println("Please enter 5 for 'Open User Profile Settings");
        System.out.println("Please enter 6 for 'Exit'");
        return msg;
    }


    static String DisplayProfileSettingMenu(){
        String msg="Profile Settings";
        System.out.println("Profile settings: ");
        System.out.println("Please enter 1 to display username");
        System.out.println("Please enter 2 to display your mail");
        System.out.println("Please enter 3 to change username");
        System.out.println("Please enter 4 to change email");
        System.out.println("Please enter 5 to change passwords");
        //System.out.println("Please enter 6 to delete your account");
        return msg;
    }

    public String ShowUsername(String a){
        System.out.println("Your username is: "+ a);
        return a;
    }

    public String ShowMail(String b){
        System.out.println("Your email is: " + b);
        return b;
    }


    public static String changeEmail(String newemail, String username ) {
        try {
            Connection connection;
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Customer",
                    "root", "Basak1447");

            Statement statement;
            statement = connection.createStatement();

            String sqll = "update Customer (email) VALUE ";


            Scanner scanner = new Scanner(System.in);


            String sqlregister = sqll + String.format("('%s')", newemail);

            String updateSql = String.format("UPDATE Customer SET Email='%s' WHERE Username='%s'", newemail, username );
            statement.executeUpdate(updateSql);
            System.out.println("Email updated successfully!");

            statement.close();
            connection.close();

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        } catch (Exception exception) {
            System.out.println(exception);
        }
        return newemail;

    }


    public static String changeUsername(String newusername, String username ) {
        try {
            Connection connection;
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Customer",
                    "root", "Basak1447");

            Statement statement;
            statement = connection.createStatement();

            String sqll = "update Customer (Username) VALUE ";


            Scanner scanner = new Scanner(System.in);


            //Checking if the username already exist
            String checkUserSql = String.format("SELECT * FROM Customer WHERE Username='%s'", newusername);
            ResultSet resultSet = statement.executeQuery(checkUserSql);

            if (resultSet.next()) {
                // Username already exists
                System.out.println("Username already exists!!");
                System.exit(1);

            } else {

                String sqlregister = sqll + String.format("('%s')", newusername);

                String updateSql = String.format("UPDATE Customer SET Username='%s' WHERE Username='%s'", newusername, username);
                statement.executeUpdate(updateSql);
                System.out.println("Username updated successfully!");

            }


            resultSet.close();
            statement.close();
            connection.close();

        } catch (Exception exception) {
            System.out.println(exception);
        }
        return newusername;

    }

    public static String deleteUser(String username, String password, String mail) {
        try {
            Connection connection;
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Customer",
                    "root", "Basak1447");

            Statement statement;
            statement = connection.createStatement();

            String sqll = "Delete from Customer where Username = '"+ username;


            String sqlregister = sqll + String.format("('%s','%s', '%s')", username, mail, password);
            statement.executeUpdate(sqlregister);
            System.out.println("Succesfully deleted the account");


            statement.close();
            connection.close();

        } catch (Exception exception) {

            System.out.println(exception);
        }
        return "username: " + null + "password: " + null + "email: " + null;

    }



    public static String changePassword(String newpassword, String username ) {
        try {
            Connection connection;
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Customer",
                    "root", "Basak1447");

            Statement statement;
            statement = connection.createStatement();

            String sqll = "update Customer (password) VALUE ";


            Scanner scanner = new Scanner(System.in);


            String sqlregister = sqll + String.format("('%s')", newpassword);

            String updateSql = String.format("UPDATE Customer SET Password='%s' WHERE Username='%s'", newpassword, username );

            statement.executeUpdate(updateSql);
            System.out.println("Password updated successfully!");

            statement.close();
            connection.close();

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        } catch (Exception exception) {
            System.out.println(exception);
        }
        return newpassword;

    }


}
