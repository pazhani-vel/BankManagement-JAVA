package service;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.*;

public class CustomerService {
    public void CreateAccount(int id,String name,int pin,int type)
    {
        try
        {
            FileWriter write = new FileWriter("../../../Data/UserCredential.txt",true);
            if(type==1)
                write.write("\n"+id+" "+name+" "+(2026+id)+" "+pin+" "+"Savings");
            else if(type==0)
                write.write("\n"+id+" "+name+" "+(2026+id)+" "+pin+" "+"Salary");

            write.close();

            FileWriter writeaccount = new FileWriter("../../../Data/Account/Account.txt",true);
            writeaccount.write("\n"+id+" "+0);
            writeaccount.close();

            System.out.println("\nACCOUNT CREATED SUCCESSFULLY\n");

        }catch(Exception e)
        {
            System.out.println(e);
            System.out.println("Error in writing the user details");
        }
    }

    public boolean ValidateUser(int id,int pin)
    {
        String userid = String.valueOf(id);
        String pass = String.valueOf(pin);

        try{
            FileReader read = new FileReader("../../../Data/UserCredential.txt");
            Scanner in = new Scanner(read);


            while(in.hasNextLine())
            {
                String[] s = in.nextLine().split(" ");
                if(s[0].equals(userid) && s[3].equals(pass))
                {
                    in.close();
                    System.out.println("\nUSER EXIST\n");
                    return true;
                }
            }

            in.close();
            read.close();
            System.out.println("\nUser not Exist\n");
            return false;
        }catch(Exception e)
        {
            System.out.println(e);
            System.out.println("The error in validating the user");
            return false;
        }
    }

    public String[] getuserdata(int id)
    {
        String userid = String.valueOf(id);

        try{
            FileReader read = new FileReader("../../../Data/UserCredential.txt");
            Scanner in = new Scanner(read);

            String res[] = new String[5];

            while(in.hasNextLine())
            {
                String[] s = in.nextLine().split(" ");
                if(s[0].equals(userid))
                {
                    res[0] = s[0];
                    res[1] = s[1];
                    res[2] = s[2];
                    res[3] = s[4];

                    in.close();
                    return res;
                }
            }

            in.close();
            read.close();

            return res;
        }catch(Exception e)
        {
            System.out.println(e);
            System.out.println("The error in validating the user");

            return null;
        }
    }


    public void deleteaccount(int id)
    {
        try{
            FileReader input = new FileReader("../../../Data/UserCredential.txt");
            FileWriter write = new FileWriter("../../../Data/temp.txt");

        Scanner in = new Scanner(input);

        while(in.hasNextLine())
        {
            String[] st = in.nextLine().split(" ");
            if(!st[0].equals(String.valueOf(id)) && st.length>1)
                    write.write("\n"+st[0]+" "+st[1]+" "+st[2]+" "+st[3]+" "+st[4]);
        }

        

            input.close();
            write.close();
            in.close();
            
            Files.copy(
                Paths.get("../../../Data/temp.txt"),
                Paths.get("../../../Data/UserCredential.txt"),
                StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("\nThe account has been deleted.\n");

        }catch(Exception e)
        {
            System.out.println(e);
            System.out.println("Error in deleting account");
        }
    }



    public void checkbalance(int id)
    {
        String userid = String.valueOf(id);
        try{
            FileReader read = new FileReader("../../../Data/Account/Account.txt");

            Scanner in = new Scanner(read);

            while(in.hasNextLine())
            {
                String[] s = in.nextLine().split(" ");
                if(s[0].equals(userid))
                {
                    System.out.println("\nThe user Account balance is "+s[1]+"\n");
                    in.close();
                    read.close();
                    return;
                }
            }

            System.out.println("\nAccount not found\n");
            in.close();
            read.close();

        }catch(Exception e)
        {
            System.out.println(e);
            System.out.println("Error in cheking the balance");
        }
        
    }


    public int getbalance(int id)
    {
        String userid = String.valueOf(id);
        try{
            FileReader read = new FileReader("../../../Data/Account/Account.txt");

            Scanner in = new Scanner(read);

            while(in.hasNextLine())
            {
                String[] s = in.nextLine().split(" ");
                if(s[0].equals(userid))
                {   
                    in.close();
                    read.close();
                    return Integer.parseInt(s[1]);
                }
            }

            in.close();
            read.close();
            return -1; // account not found

        }catch(Exception e)
        {
            System.out.println(e);
            System.out.println("Error in cheking the balance");
            return -1; // error occurred
        }
        
    }

    public boolean AmountTransferred(int accountnum,int amt)
    {
        String accountnumber = String.valueOf(accountnum);

        try{

            FileReader ReadUser = new FileReader("../../../Data/UserCredential.txt");

            CustomerService obj = new CustomerService();
            Scanner inputUser = new Scanner(ReadUser);
            
            int receiverid = -1;

            while(inputUser.hasNextLine())
            {
                String[] s = inputUser.nextLine().split(" ");
                if(s.length>1 && s[2].equals(accountnumber))
                {
                    receiverid = Integer.parseInt(s[0]);
                    break;
                }
            }

            if(receiverid==-1)
            {
                System.out.println("There is no such Account Holder");
                inputUser.close();
                return false;
            }


            inputUser.close();
            obj.deposit(receiverid, amt);
            System.out.println("\nTRANSACTION SUCCESSULLY COMPLETED\n");
            return true; 

        }catch(Exception e)
        {
            System.out.println(e);
            System.out.println("Error in Amount Transaction");
            return false;
        }
    }
    
    public void deposit(int id,int amt)
    {
        String userid = String.valueOf(id);

        try{
            FileReader read = new FileReader("../../../Data/Account/Account.txt");
            FileWriter write = new FileWriter("../../../Data/Account/temp.txt");

            Scanner in = new Scanner(read);
            int f = 0;

            while(in.hasNextLine())
            {
                String[] s = in.nextLine().split(" ");
                if(s[0].equals(userid))
                {
                    f=1;
                    int newamount = Integer.parseInt(s[1])+amt;
                    write.write("\n"+userid+" "+String.valueOf(newamount));
                }
                else{
                    if(s.length>1)
                        write.write("\n"+s[0]+" "+s[1]);
                }
            }

            if(f==0) System.out.println("\nThe account not found\n");
            else    System.out.println("\nDEPOSITED : "+amt+"\n");

            in.close();
            write.close();
            read.close();

            Files.copy(
    Paths.get("../../../Data/Account/temp.txt"),
    Paths.get("../../../Data/Account/Account.txt"),
    StandardCopyOption.REPLACE_EXISTING
);

        }catch(Exception e)
        {
            System.out.println(e);
            System.out.println("Error in cheking the balance");
        }
    }

    public void withdraw(int id,int amt)
    {
        String userid = String.valueOf(id);

        try{
            FileReader read = new FileReader("../../../Data/Account/Account.txt");
            FileWriter write = new FileWriter("../../../Data/Account/temp.txt");

            Scanner in = new Scanner(read);
            int f = 0;

            while(in.hasNextLine())
            {
                String[] s = in.nextLine().split(" ");
                if(s[0].equals(userid))
                {
                    int currentamount = Integer.parseInt(s[1]);
                    f = 1;
                    if(currentamount >= amt)
                    {
                        write.write("\n"+userid+" "+String.valueOf(currentamount-amt));
                    }else {
                        System.out.println("\nINSUFFICIENT BALANCE");
                        in.close();
                        write.close();
                        read.close();
                        return;
                    }
                }
                else{
                    if(s.length>1)
                        write.write("\n"+s[0]+" "+s[1]);
                }
            }

            
            in.close();
            write.close();
            read.close();

            Files.copy(
    Paths.get("../../../Data/Account/temp.txt"),
    Paths.get("../../../Data/Account/Account.txt"),
    StandardCopyOption.REPLACE_EXISTING
);

            if(f==1) System.out.println("\nWithdrawn "+amt+"\n");
            else System.out.println("\nThe account not found\n");

        }catch(Exception e)
        {
            System.out.println(e);
            System.out.println("Error in cheking the balance");
        }
    }

    public int NumberOfCustomer()
    {
        int count = 0;
        
        try{
            FileReader read = new FileReader("../../../Data/UserCredential.txt");
            Scanner in = new Scanner(read);

            while(in.hasNextLine())
            {
                in.nextLine();
                count++;
            }

            read.close();
            in.close();

            return count;
        }catch(Exception e)
        {
            System.out.println(e);
            System.out.println("The error in finding number of customer.");
        }

        return 0;
    }

    public void Transaction(int id,String task)
    {
        String userid = String.valueOf(id);

        try{
            FileWriter write = new FileWriter("../../../Data/Transaction/Transaction.txt",true);
            write.write("\n"+userid+" "+task);

            write.close();

        }catch(Exception e)
        {
            System.out.println(e);
            System.out.println("Error in transaction entering");
        }
    }

    public void Transaction(String task)
    {

        try{
            FileWriter write = new FileWriter("../../../Data/Transaction/Transaction.txt",true);
            write.write("\nAdmin"+" "+task);

            write.close();

        }catch(Exception e)
        {
            System.out.println(e);
            System.out.println("Error in transaction entering");
        }
    }
}
