package service;

import java.io.FileReader;
import java.util.*;

public class AdminService {
    public void ListAllAccount()
    {
        try
        {
            FileReader read = new FileReader("../../../Data/UserCredential.txt");
            Scanner in = new Scanner(read);

            System.out.println("\nBank Accounts\n------------------------------------------------------------------------------------------------------------\n");

            while(in.hasNextLine())
            {
                String[] s = in.nextLine().split(" ");

                if(s.length>1)
                {
                    System.out.println("ID:"+s[0]+" Name:"+s[1]+" Account Nunber:"+s[2]+" Type:"+s[4]);
                }
            }

            System.out.println("-------------------------------------------------------------------------------------------------------------");
            in.close();
            read.close();
        }catch(Exception e)
        {
            System.out.println(e);
            System.out.println("Error in listing all account");
        }
    }

    public void BankBalance()
    {
        try
        {
            int total = 0;

            FileReader read = new FileReader("../../../Data/Account/Account.txt");
            Scanner in = new Scanner(read);

            while(in.hasNextLine())
            {
                String[] s = in.nextLine().split(" ");

                if(s.length>1)
                {
                    total = total + Integer.parseInt(s[1]);
                }
            }

            System.out.println("\nThe Bank Balance = "+total);

            in.close();
            read.close();
        }catch(Exception e)
        {
            System.out.println(e);
            System.out.println("Error in listing all account");
        }
    }


    public void AccountWithMinBalance(int bal)
    {
        try
        {
            FileReader read = new FileReader("../../../Data/Account/Account.txt");
            Scanner in = new Scanner(read);

            System.out.println("\nBank Accounts with Min Balance\n------------------------------------------------------------------------------------------------------------\n");

            while(in.hasNextLine())
            {
                String[] s = in.nextLine().split(" ");

                if(s.length>1)
                {
                    int amt = Integer.parseInt(s[1]);
                    if(amt>=bal)
                    {
                        System.out.println("ID:"+s[0]);
                    }
                }
            }

            System.out.println("-------------------------------------------------------------------------------------------------------------");

            
            in.close();
            read.close();
        }catch(Exception e)
        {
            System.out.println(e);
            System.out.println("Error in listing all account");
        }
    }

}
