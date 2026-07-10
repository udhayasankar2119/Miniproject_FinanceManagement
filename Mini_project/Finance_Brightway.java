package Mini_project;

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
 
interface finace{
	void Register(String user_name,String pass);
	boolean login(String user_name,String pass);
	void deposite(String user,double amount) throws InterruptedException; 
	void loan(String user,double l_amount) throws InterruptedException;
}

class home implements finace
{
	public void Register(String user_name,String pass)
	{
		Scanner sc=new Scanner(System.in);
		
		File f=new File("C:\\Users\\udhayasankar\\OneDrive\\Desktop\\Finance.txt");
		
		try 
		{
		FileWriter fw=new FileWriter(f,true);
		fw.write(user_name+","+pass+"\n");
		fw.close();
		System.out.println("====🙏👍 Register Successfully 👍===");
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
	public boolean login(String user_name,String pass)
	{
		File f=new File("C:\\Users\\udhayasankar\\OneDrive\\Desktop\\Finance.txt");
		try 
		{
			Scanner file=new Scanner(f);
			while(file.hasNext())
			{
				String line=file.nextLine();
				
				String data[]=line.split(",");
				
				if(data[0].equals(user_name) && data[1].equals(pass))
				{
					file.close();
					return true;
				}
				}
			
			file.close();
			
		} 
		catch (Exception e) 
		{
			System.out.println(e);
		}
		return false;
		
	}
	public void deposite(String user,double amount) throws InterruptedException  
	{
		Scanner sc=new Scanner(System.in);
	    double interst=amount*12/100;
		double total=amount+interst;
		saveTransaction(user,"Deposit",amount,"Interest : "+interst+"\nTotal Amount : "+total);
		
		System.out.println("\n============ Brightway =================");
		System.out.println("\nYour depostie amount : ₹"+amount+"\n\nyour Interst         : ₹"+interst);
		System.out.println("\nAfter 1 year you withdraw your amount is ₹"+total);
		System.out.println("\n\n============ 🙏Thank you =================\n");
		
		Thread.sleep(1200);
		System.out.println("\n Enter 1 back to menu");
		System.out.println("\n Enter 2 Exit");
		int m=sc.nextInt();
		if(m==1)
		{
			return;
		}
		else {
			 System.out.println("==== 🙏 Thank you for using Brightway Finance ===");
			    System.exit(0);
		}
	}
	public void loan(String user,double l_amount) throws InterruptedException
	{
		
		if(l_amount==2000 || l_amount== 5000 || l_amount==10000)
		{
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter Loan pay duration \n1.3 month \n2.6 month \n3.10 month");
			
			int month=sc.nextInt();
			double interst=l_amount*5/100;
			double loan=l_amount/month;
			double loan2=loan+interst;
			saveTransaction(user,"Loan",l_amount,"Period           : "+month+" month"+"\nMonthly EMI      : "+Math.round(loan2));
			
			System.out.println("\n============ Brightway =================");
			System.out.println("\nYour loan amount : "+l_amount);
			System.out.println("\nPeriod           : "+month+" month");
			System.out.println("\nMonthly EMI      :"+" "+Math.round(loan2));
			System.out.println("\n============🙏Thank you =================\n");
			
			Thread.sleep(1200);
			System.out.println("\n Enter 1 back to menu");
			System.out.println("\n Enter 2 Exit");
			int m=sc.nextInt();
			if(m==1)
			{
				return;
			}
			else {
				 System.out.println("==== 🙏 Thank you for using Brightway Finance🎉🙏 =====");
				    System.exit(0);
			}
			
		}
		else
		{
			System.out.println("You not eligible "+l_amount+" this loan.");
			Thread.sleep(1200);
			System.out.println("press 1 back to loan \nPress 2 Exit");
			
			Scanner sc=new Scanner(System.in);
			int choice=sc.nextInt();
			
			if(choice==1)
			{
				 System.out.println("Select your loan amount");
				 System.out.println("\n🙏👉Your Eligible loan amount "+"\n1.2000"+"\n2.5000"+"\n3.10000");
				 
				 Thread.sleep(1200);
				 System.out.println("Enter the amount : ");
				 
				 double new_amount=sc.nextInt();
				 loan(user, new_amount);
			}
			else
			{
				System.out.println("=====Thank you for Use Brightway=====");
			}
		}
	}
	public void saveTransaction(String user,String type,
            double amount,
            String details)
	{
		try
		{
			File f = new File("C:\\Users\\udhayasankar\\OneDrive\\Desktop\\Transaction.txt");

			FileWriter fw = new FileWriter(f,true);

			fw.write("\n========================================\n");
			fw.write("User Name        : "+user+"\n");
			fw.write("Transaction Type : "+type+"\n");
			fw.write("Amount           : "+amount+"\n");
			fw.write(details+"\n");
			fw.write("========================================\n");

			fw.close();
			}
		catch(Exception e)
		{
			System.out.println(e);
			}
		}
	}

public class Finance_Brightway {

	public static void main(String[] args) throws InterruptedException {
		
		 home h=new home();
		 Scanner sc=new Scanner(System.in);
		 
		 System.out.println("======== Welcome to Brightway Finance 🙏🤝=========");
		 
		 System.out.println("\nEnter the option \nRegister / Login");
		 String user=sc.next();
		 String user_login = null;
		 String r="Register";
		 String l="Login";
		 
		 //Register
		 if(r.equalsIgnoreCase(user))
		 {
			 while(true)
			 {
			 System.out.println("Enter the user name :");
			 String user_name=sc.next();
			 System.out.println("Enter the New Password :");
			 String pword=sc.next();
			 System.out.println("Re-Enter the new password");
			 String pword2=sc.next();
			 if(pword.equals(pword2))
				 {
					// System.out.println("Register Successfully ");
					 h.Register(user_name, pword2);
					 boolean status = false;

					 while(!status)
					 {
					     System.out.println("\nPlease Login");

					     System.out.println("Enter user name");
					     user_login = sc.next();

					     System.out.println("Enter password");
					     String user_pass = sc.next();

					     status = h.login(user_login, user_pass);

					     if(status)
					     {
					         System.out.println("👍🤩🎉Login Successfully👏👏\n");
					         
					     }
					     else
					     {
					         System.out.println("Invalid username or password");
					     }
					 }
					 break;
				 }
			 else
			 {
			 System.out.println("\n👎Password Missmatch👎");
			 System.out.println("🙏Please try again???....\n");
			 }
			 }
		 }	
		 //login
		 else if(l.equalsIgnoreCase(user))
		 {
			 boolean status =false;
			 while(!status)
			 {
			 System.out.println("Enter user name");
			 
			 user_login=sc.next();
			 
			 System.out.println("Enter the password ");
			 
			 String user_pass=sc.next();
			 
			 status=h.login(user_login, user_pass);
			 if(status)
			 {
				 System.out.println("Login Successfully");
			 }
			 else
			 {
				 System.out.println("Invalid username or password");
			 }
		}
	    }
		 else
		 {
			 System.out.println("Enter the correct option");
			 
			 return;
		 }
		 
		 while(true)
		 {
		 
		 System.out.println("\n\n     ...🎉🙏Welcome "+user_login+"...   ");
		 System.out.println("\nPlease enter your option");
		 System.out.println("\n 1.Deposite"+"\n 2.Loan");
		 
		 String option=sc.next();
		 String a="Deposite";
		 String b="Loan";
		 
		 //Deposite
		 if(option.equalsIgnoreCase(a))
		 {
			 System.out.println("\n🙏👇Enter your deposite amount per year ");
			 
			 int dep_amount=sc.nextInt();
			 h.deposite(user_login,dep_amount);
			 Thread.sleep(1500);

		 }
		 
		 //loan
		 else if(b.equalsIgnoreCase(option))
		 {
			 System.out.println("Select your loan amount");
			 System.out.println("\n🙏🙏👉Your Eligible loan amount "+"\n1.2000"+"\n2.5000"+"\n3.10000");
			 
			 Thread.sleep(1200);
			 System.out.println("Enter the amount : ");
			 
			 int l_amount=sc.nextInt();
			 h.loan(user_login,l_amount);

			// break;
		 }
		 else
		 {
			System.out.println("Enter correct option Deposite / loan");
			System.out.println("Please try again..");
			Thread.sleep(1500);
			//continue;
		 }

		}
	}
		
	}


