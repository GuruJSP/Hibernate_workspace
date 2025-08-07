package org.jsp.hibernateproject;

import java.util.Scanner;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class FetchAndUpdate 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Employee id to update ");
		int id=sc.nextInt();
		
		Configuration conf=new Configuration();
		conf.configure();//Loading 
		SessionFactory sef=conf.buildSessionFactory();//Validate 
		Session ses=sef.openSession();
		Transaction tran=ses.getTransaction();
		tran.begin();
		Employee e=ses.get(Employee.class, id);//Persistent State
		if(e!=null)
		{
			e.setPassword("rahul1234");
			e.setEmail("rahul@gmail.com");
			tran.commit();
			
		}
		else 
		{
			System.err.println("Employee record is not updated since you have entered wrong id");
			
		}
		
		
	}

}
