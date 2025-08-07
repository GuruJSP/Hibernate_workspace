package org.jsp.hibernateprojjpa;
import java.util.Scanner;

import javax.persistence.*;
public class FindMerchantById 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Merchant id to find Merchant");
		int id=sc.nextInt();
		
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
		EntityManager man=fac.createEntityManager();
		Merchant m=man.find(Merchant.class,id);
		if(m!=null)
		{
			System.out.println(m);
		}
		else
		{
			System.err.println("No Merchant Found Since id is invalid");
		}
	}

}








