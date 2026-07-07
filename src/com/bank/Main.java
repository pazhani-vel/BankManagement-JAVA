import java.util.*;

import service.CustomerService;
import service.AdminService;

public class Main {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        CustomerService cs = new CustomerService();
        AdminService ad = new AdminService();

        while (true) {

            System.out.println("\n========== BANK ==========");
            System.out.println("1. Existing Customer");
            System.out.println("2. Create Account");
            System.out.println("3. Admin");
            System.out.println("4. Exit");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter User ID : ");
                    int id = sc.nextInt();

                    System.out.print("Enter PIN : ");
                    int pin = sc.nextInt();

                    // Verify User
                    boolean valid = cs.ValidateUser(id, pin);

                    if (valid) {
                        cs.Transaction(id,"login");

                        System.out.println("-------------WELCOME SIR/MAM-------------");
                        customerMenu(sc, cs, id, pin);
                    } else {

                        System.out.println("Invalid ID or PIN");
                    }

                    break;

                case 2:

                    System.out.print("Enter Name : ");
                    String name = sc.next();

                    System.out.print("Enter PIN : ");
                    int newPin = sc.nextInt();

                    System.out.println("1. Savings");
                    System.out.println("0. Salary");
                    int type = sc.nextInt();

                    int newId = cs.NumberOfCustomer() + 1001;

                    cs.CreateAccount(newId, name, newPin, type);

                    System.out.println("Your User ID : " + newId);

                    cs.Transaction(newId,"login");

                    System.out.println("-------------WELCOME SIR/MAM-------------");
                    customerMenu(sc, cs, newId, newPin);

                    break;

                case 3:
                    System.out.print("\n-----------------------------WELCOME ADMIN--------------------------------\n");
                    cs.Transaction("login");
                    AdminMenu(sc, ad, cs);
                    break;

                case 4:

                    System.out.println("---------THANK YOU FOR USING OUR BANKING SYSTEM---------");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }

        }
    }   


    
    static void customerMenu(Scanner sc, CustomerService cs, int id, int pin) {

        String[] user = cs.getuserdata(id);

        System.out.println("\n-------------ACCOUNT DETAILS--------------");
        if (user != null && user[0] != null) {
                System.out.println("ID: " + user[0]);
                System.out.println("Name: " + user[1]);
                System.out.println("Account Number: " + user[2]);
                System.out.println("Type: " + user[3]+"\n");
                System.out.println("\n-----------------------------------------");
            } 
        else{
                System.out.println("Account details not found");
            }

        while (true) {

            System.out.println("\n=============== CUSTOMER MENU ==============");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Delete Account");
            System.out.println("5. Account Details");
            System.out.println("6. Amount Transaction");
            System.out.println("7. Logout");
            System.out.print("Enter Choice : ");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:

                    cs.checkbalance(id);
                    break;

                case 2:

                    System.out.print("Enter Amount : ");
                    int dep = sc.nextInt();

                    cs.deposit(id, dep);
                    cs.checkbalance(id);

                    break;

                case 3:

                    System.out.print("Enter Amount : ");
                    int with = sc.nextInt();

                    cs.withdraw(id, with);
                    cs.checkbalance(id);

                    break;

                case 4:

                    cs.deleteaccount(id);
                    return;

                case 5:
                    String[] data = cs.getuserdata(id);

                    System.out.println("\n-------------ACCOUNT DETAILS--------------");
                    if (data != null && data[0] != null) {
                            System.out.println("ID: " + data[0]);
                            System.out.println("Name: " + data[1]);
                            System.out.println("Account Number: " + data[2]);
                            System.out.println("Type: " + data[3]+"\n");
                        } 
                    else{
                            System.out.println("Account details not found");
                        }
                    break;
                
                case 6:
                    int AvailBalance = cs.getbalance(id);
                    int amt,accountno;
                    System.out.print("Enter Amount : ");
                    amt = sc.nextInt();

                    System.out.print("Enter Account Number : ");
                    accountno = sc.nextInt();

                    if(amt>AvailBalance){
                        System.out.println("\nInsufficient Balance you have only " + AvailBalance + " in your account");
                    }
                    else if(amt>0 && amt<=AvailBalance){
                        cs.withdraw(id, amt);
                        boolean check = cs.AmountTransferred(accountno, amt);

                        if(check)
                        {
                            cs.Transaction(id,"AmountTranaction");
                        }else{
                            cs.deposit(id, amt);
                        }
                        
                    }
                    else
                    {
                        System.out.println("\nEnter a valid amount");
                    }
                    break;

                case 7:
                    System.out.println("\nThe user "+id+" logged out");
                    cs.Transaction(id,"logout");
                    return;

                default:

                    System.out.println("Invalid Choice");
            }

        }

    }

    

    static void AdminMenu(Scanner sc, AdminService ad,CustomerService cs) {

        while (true) {

            System.out.println("\n=============== ADMIN MENU ==============");
            System.out.println("1. List All Account");
            System.out.println("2. Bank Balance");
            System.out.println("3. Account with Minimum Balance");
            System.out.println("4. Get User by Id");
            System.out.println("5. Logout");
            System.out.print("Enter Choice : ");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:

                    ad.ListAllAccount();
                    break;

                case 2:

                    ad.BankBalance();

                    break;

                case 3:
                    ad.AccountWithMinBalance(500);
                    break;

                case 4:
                    int id;
                    System.out.print("Enter User ID:");
                    id = sc.nextInt();

                    String[] data = cs.getuserdata(id);

                    System.out.println("\n-------------ACCOUNT DETAILS--------------");
                    if (data != null && data[0] != null) {
                            System.out.println("ID: " + data[0]);
                            System.out.println("Name: " + data[1]);
                            System.out.println("Account Number: " + data[2]);
                            System.out.println("Type: " + data[3]+"\n");
                        } 
                    else{
                            System.out.println("Account details not found");
                        }
                    break;

                case 5:
                    System.out.println("\nThe Admin logged out");
                    cs.Transaction("logout");
                    return;

                default:

                    System.out.println("Invalid Choice");
            }

        }

    }
    
}
