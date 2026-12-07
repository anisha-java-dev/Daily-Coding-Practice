package com.OOP;

import java.util.ArrayList;
import java.util.Scanner;

class Details
{
	private int pin;
	private double accountBalance;
	
	public Details(int pin, double accountBalance)
	{
		this.setAccountBalance(accountBalance);
		this.setPin(pin);
	}
	
	public void setAccountBalance(double accountBalance)
	{
		this.accountBalance=accountBalance;
	}
	
	public double getAccountBalance()
	{
		return accountBalance;
	}
	
	public void setPin(int pin)
	{
		this.pin=pin;
	}
	
	public int getPin()
	{
		return pin;
	}
}

public class EncapsulationDAY1 {
	
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		ArrayList<Details> cus=new ArrayList<> ();
		ArrayList<Double> withdrow=new ArrayList<> ();
		ArrayList<Double> deposit=new ArrayList<> ();
		
		cus.add(new Details(12345,24000));
		cus.add(new Details(13579,25000));
		cus.add(new Details(98765,65000));
		
		int choice;
		boolean checkPin=false; 
		
		try
		{
			System.out.print("Enter a Pin= ");
			int userPin=sc.nextInt();
			
			
			for(Details d: cus)
			{
				if(userPin==d.getPin())
				{
					do
					{
						checkPin=true;
						System.out.println();
						System.out.println("---------------------------");
						System.out.println("   ATM Managemnet System   ");
						System.out.println("---------------------------");
						System.out.println("1.Show Balance.");
						System.out.println("2.Withdrow Money.");
						System.out.println("3.Deposit Money.");
						System.out.println("4.Mini Statement.");
						System.out.println("5.Exit.");
						System.out.println();
						System.out.print("Enter your Choice=");
						choice=sc.nextInt();
						sc.nextLine();
						System.out.println();
						
						switch(choice)
						{
						
						case 1:
							System.out.println("Balance is "+d.getAccountBalance());
							break;
							
						case 2:
							System.out.print("Enter Amount to Withdrow= ");
							double with=sc.nextDouble();
							if(with > 0 && d.getAccountBalance() > with)
							{
								double sub=d.getAccountBalance() - with;
								System.out.println("Money Withdrow Successfully.");
								d.setAccountBalance(sub);
								withdrow.add(with);
							
							}
							else
							{
								System.out.println("Invalid Amount!!!!");
							
							}
							break;
							
						case 3:
							System.out.print("Enter Amount to Deposit= ");
							double depo=sc.nextDouble();
							if(depo > 0)
							{
								double add=d.getAccountBalance() + depo;
								System.out.println("Money Deposited Successfully.");
								d.setAccountBalance(add);
								deposit.add(depo);
							
							}
							else
							{
								System.out.println("Invalis Amount!!!!");
							
							}
							break;
						
						case 4:
							if(!withdrow.isEmpty() || !deposit.isEmpty())
							{
								System.out.println("-----Mini Statement-----");
								for(double a:withdrow)
								{
									System.out.println("Withdrow Amount: "+a);
								}
								for(double b:deposit)
								{
									System.out.println("Deposit Amount: "+b);
								}
								System.out.println("Balance: "+d.getAccountBalance());
							}
							else
							{
								System.out.println("No Tansaction History!!!!");
							}
							break;
						
						case 5:
							System.out.println("Thank You for visiting ATM...");
							break;
							
						default:
							System.out.println("Invalid Choice!!!!");
							break;	
							
						}
					}while(choice!=5);
				}
			}
			if(!checkPin)
			{
				System.out.println("Invalid Pin!!!!");
			}
		
		}
	
		catch(Exception e)
		{
			System.out.println("Enter Numbers Only!!!!");
		}
	}
}
