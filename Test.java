import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
//Test class constructs the structure of the E Commerce System where users choose their choices.

public class Test {

    public static void main(String[] args) throws SQLException, ClassNotFoundException {

        User user = new User();

        ArrayList<CreditCard> creditCards=new ArrayList<>();

        Scanner scanner = new Scanner(System.in);
        System.out.print("-----------LOGINPAGE-----------");
        System.out.println();


        int chc = 0;
        Application application = new Application("SHOPEAS");
        Product product = new Product();


        System.out.println("Hello 'SHOPEAS'");
        System.out.println("Please enter 1 for to 'Sign Up'");
        System.out.println("Please enter 2 for to 'Log In'");
        int chc2 = scanner.nextInt();
        boolean isTrue = true;
        if (chc2 == 1) {
            System.out.println("Please enter your username: ");
            String username = scanner.next();
            System.out.println("Please enter your password: ");
            String password = scanner.next();
            System.out.println("Please enter your mail: ");
            String mail = scanner.next();
            user.signUp(username, password, mail);
            // Here, registration page
            while (isTrue) {
                if (user.isAdmin(username, password)) { //if user is admin
                    user.DisplayAdminMenu();
                    chc = scanner.nextInt();
                    switch (chc) {
                        case 1:
                            product.getProduct(); //Here, admin can add new products
                            break;
                        case 2:
                            System.out.println("1:Search By Model and Name\n"+"2:Search By Price\n"+"3:Search By Model, Name and Price \n");
                            int ch=scanner.nextInt();
                            if (ch==1){
                                System.out.println("Please enter a letter to search product:");
                                scanner.nextLine();
                                String searchKy = scanner.nextLine();
                                product.searchProducts(searchKy);
                            }
                            else if(ch==2){

                                System.out.println("Please enter minimum price you want"
                                        + "Lower limit: " );
                                int minPrice=scanner.nextInt();


                                System.out.println("Please enter maximum price you want"
                                        + "upper limit: " );
                                int maxPrice=scanner.nextInt();
                                product.filterByPrice(minPrice,maxPrice);
                            }
                            else {
                                System.out.println("Please enter a letter to search product:");
                                scanner.nextLine();
                                String searchKy = scanner.nextLine();
                                System.out.println();
                                System.out.println("Please enter minimum price you want"
                                        + "Lower limit: " );
                                int minPrice=scanner.nextInt();


                                System.out.println("Please enter maximum price you want"
                                        + "upper limit: " );
                                int maxPrice=scanner.nextInt();


                                product.searchAndFilterProducts(searchKy,minPrice,maxPrice);}
                            break;
                        case 3:
                            user.add();
                            break;
                        case 4:
                            // credit kart part will add
                        case 5:
                            User.DisplayProfileSettingMenu();
                            int profilechc = scanner.nextInt();
                            switch (profilechc){
                                case 1:
                                    //System.out.println(user.ShowUsername(holdUsername));
                                    user.ShowUsername(username);
                                    break;

                                case 2:
                                    //System.out.println(user);
                                    user.ShowMail(mail);
                                    break;
                                case 3:
                                    System.out.println("new username? ");
                                    String newUsername = scanner.nextLine();
                                    user.changeUsername(newUsername,username);
                                    username=newUsername;
                                    break;
                                default:
                                    break;
                            }
                            break;
                        case 6:
                            user.logOut();
                            break;
                        default:
                            break;
                    }
                } else {
                    user.DisplayCustomerMenu();
                    chc = scanner.nextInt();
                    switch (chc) {
                        case 1:
                            product.getProduct();
                            break;
                        case 2:
                            System.out.println("1:Search By Model and Name\n"+"2:Search By Price\n"+"3:Search By Model, Name and Price \n");
                            int ch=scanner.nextInt();
                            if (ch==1){
                                System.out.println("Please enter a letter to search product:");
                                scanner.nextLine();
                                String searchKy = scanner.nextLine();
                                product.searchProducts(searchKy);
                            }
                            else if(ch==2){

                                System.out.println("Please enter minimum price you want"
                                        + " Lower limit: " );
                                int minPrice=scanner.nextInt();


                                System.out.println("Please enter maximum price you want"
                                        + " Upper limit: " );
                                int maxPrice=scanner.nextInt();
                                product.filterByPrice(minPrice,maxPrice);
                            }
                            else {
                                System.out.println("Please enter a letter to search product:");
                                scanner.nextLine();
                                String searchKy = scanner.nextLine();
                                System.out.println();
                                System.out.println("Please enter minimum price you want"
                                        + " Lower limit: " );
                                int minPrice=scanner.nextInt();


                                System.out.println("Please enter maximum price you want"
                                        + " Upper limit: " );
                                int maxPrice=scanner.nextInt();


                                product.searchAndFilterProducts(searchKy,minPrice,maxPrice);}
                            break;
                        case 3:
                            System.out.println("we will add later");
                            break;
                        case 4:
                            user.displayCreditCard(creditCards);// credit card part will be added.
                        case 5:
                            User.DisplayProfileSettingMenu();
                            int profilechc = scanner.nextInt();
                            if (profilechc==1){
                                user.ShowUsername(username);
                            }
                            else if (profilechc==2){
                                user.ShowMail(mail);
                            } else if (profilechc==3) {
                                System.out.println("new username? ");
                                scanner.nextLine();
                                String newUsername = scanner.nextLine();
                                user.changeUsername(newUsername,username);
                                username=newUsername;
                            } else if (profilechc==4) {
                                System.out.println("new email? ");
                                scanner.nextLine();
                                String newmail = scanner.nextLine();
                                user.changeEmail(newmail, username);
                                mail=newmail;
                            } else if (profilechc==5) {
                                System.out.println("new password? ");
                                scanner.nextLine();
                                String newpass = scanner.nextLine();
                                user.changePassword(newpass,username);
                                password=newpass;
                            } else if (profilechc==6) {
                                System.out.println("Sorry to see you go... ");
                                user.deleteUser(username,password,mail);
                            }
                            else {
                                System.out.println("Wrong Number");
                            }
                            System.out.println("Main menü");
                            break;
                        case 6:
                            user.logOut();
                            break;
                        default:
                            break;
                    }


                }
            }
        } else if (chc2 == 2) {
            System.out.println("Please enter your username: ");
            String username = scanner.next();
            System.out.println("Please enter your password: ");
            String password = scanner.next();
            System.out.println("Please enter your mail: ");
            String mail = scanner.next();
            user.login(username, password);
            boolean isT=true;
            while (isT){
            while (user.login(username,password).equals("Login Successful") ) {
                if (user.isAdmin(username, password)) { //if user is admin
                    user.DisplayAdminMenu();
                    chc = scanner.nextInt();
                    switch (chc) {
                        case 1:
                            product.getProduct(); //Here, admin can add new products
                            break;
                        case 2:
                            System.out.println("1:Search By Model and Name\n"+"2:Search By Price\n"+"3:Search By Model, Name and Price \n");
                            int ch=scanner.nextInt();
                            if (ch==1){
                                System.out.println("Please enter a letter to search product:");
                                scanner.nextLine();
                                String searchKy = scanner.nextLine();
                                product.searchProducts(searchKy);
                            }
                            else if(ch==2){

                                System.out.println("Please enter minimum price you want"
                                        + " Lower limit: " );
                                int minPrice=scanner.nextInt();


                                System.out.println("Please enter maximum price you want"
                                        + " Upper limit: " );
                                int maxPrice=scanner.nextInt();
                                product.filterByPrice(minPrice,maxPrice);
                            }
                            else {
                                System.out.println("Please enter a letter to search product:");
                                scanner.nextLine();
                                String searchKy = scanner.nextLine();
                                System.out.println();
                                System.out.println("Please enter minimum price you want"
                                        + " Lower limit: " );
                                int minPrice=scanner.nextInt();


                                System.out.println("Please enter maximum price you want"
                                        + " Upper limit: " );
                                int maxPrice=scanner.nextInt();


                                product.searchAndFilterProducts(searchKy,minPrice,maxPrice);}
                            break;
                        case 3:
                            user.add();
                            break;
                        case 4:
                            System.out.println("We will add this part later"); // credit kart part will add
                            break;
                        case 5:
                            User.DisplayProfileSettingMenu();
                            int profilechc = scanner.nextInt();
                            switch (profilechc){
                                case 1:
                                    //System.out.println(user.ShowUsername(holdUsername));
                                    user.ShowUsername(username);
                                    break;

                                case 2:
                                    //System.out.println(user);
                                    user.ShowMail(mail);
                                    break;
                                case 3:
                                    System.out.println("new username? ");
                                    String newUsername = scanner.nextLine();
                                    user.changeUsername(newUsername,username);
                                    username=newUsername;
                                    break;
                                default:
                                    break;
                            }
                            break;
                        case 6:
                            user.logOut();
                            break;
                        default:
                            break;
                    }
                } else {
                    user.DisplayCustomerMenu();
                    chc = scanner.nextInt();
                    switch (chc) {
                        case 1:
                            product.getProduct();
                            break;
                        case 2:
                            System.out.println("1:Search By Model and Name\n"+"2:Search By Price\n"+"3:Search By Model, Name and Price \n");
                            int ch=scanner.nextInt();
                            if (ch==1){
                                System.out.println("Please enter a letter to search product:");
                                scanner.nextLine();
                                String searchKy = scanner.nextLine();
                                product.searchProducts(searchKy);
                            }
                            else if(ch==2){

                                System.out.println("Please enter minimum price you want"
                                        + " Lower limit: " );
                                int minPrice=scanner.nextInt();


                                System.out.println("Please enter maximum price you want"
                                        + " Upper limit: " );
                                int maxPrice=scanner.nextInt();
                                product.filterByPrice(minPrice,maxPrice);
                            }
                            else {
                                System.out.println("Please enter a letter to search product:");
                                scanner.nextLine();
                                String searchKy = scanner.nextLine();
                                System.out.println();
                                System.out.println("Please enter minimum price you want"
                                        + " Lower limit: " );
                                int minPrice=scanner.nextInt();


                                System.out.println("Please enter maximum price you want"
                                        + " Upper limit: " );
                                int maxPrice=scanner.nextInt();


                                product.searchAndFilterProducts(searchKy,minPrice,maxPrice);}
                            break;
                        case 3:
                            product.getProduct();
                            System.out.println("Please enter the name of the product ");
                            System.out.println("that you want to add your shopping card.");
                            String pName= scanner.nextLine();
                            user.ShoppingCard(product,username);
                            user.displayCreditCard(creditCards);
                            break;
                        case 4:
                            System.out.println("Please enter your credit card number:");
                            int cNum= scanner.nextInt();
                            scanner.nextLine();
                            System.out.println("Please enter your credit card name:");
                            String name=scanner.nextLine();

                            user.addingCreditCard(creditCards);
                            System.out.println("If you want to delete your credit card please enter 1 or enter 2 to back main menu");
                            int numb=scanner.nextInt();
                            if (numb==1){
                                user.deleteCreditCard(creditCards);
                                user.displayCreditCard(creditCards);
                            }
                            break;
                        case 5:
                            User.DisplayProfileSettingMenu();
                            int profilechc = scanner.nextInt();
                            if (profilechc==1){
                                user.ShowUsername(username);
                            }
                            else if (profilechc==2){
                                user.ShowMail(mail);
                            } else if (profilechc==3) {
                                System.out.println("new username? ");
                                scanner.nextLine();
                                String newUsername = scanner.nextLine();
                                user.changeUsername(newUsername,username);
                                username=newUsername;
                            } else if (profilechc==4) {
                                System.out.println("new email? ");
                                scanner.nextLine();
                                String newmail = scanner.nextLine();
                                user.changeEmail(newmail, username);
                                mail=newmail;
                            } else if (profilechc==5) {
                                System.out.println("new password? ");
                                scanner.nextLine();
                                String newpass = scanner.nextLine();
                                user.changePassword(newpass,username);
                                password=newpass;
                            } else if (profilechc==6) {
                                System.out.println("Sorry to see you go... ");
                                user.deleteUser(username,password,mail);
                                User.logOut();
                            }
                            else {
                                System.out.println("Wrong Number");
                            }
                            System.out.println("Main menü");
                            break;
                        case 6:
                            user.logOut();
                            break;
                        default:
                            break;
                    }
                }
            }
        }
        }
        else {
            System.out.println("Please enter 1 or 2");
        }



    }

    public boolean isAdmin(String username, String password) {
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
                System.out.println("isAdmin: " + isAdmin);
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







}


