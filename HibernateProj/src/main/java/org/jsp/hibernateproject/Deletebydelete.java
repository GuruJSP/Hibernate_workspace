package org.jsp.hibernateproject;
import java.util.Scanner;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
public class Deletebydelete 
{
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter employee id to delete");
		int eid=sc.nextInt();
		
		Configuration conf=new Configuration();
		conf.configure();//Loading 
		SessionFactory sef=conf.buildSessionFactory();//Validate 
		Session ses=sef.openSession();
		Transaction tran=ses.getTransaction();
		tran.begin();
		Employee e=ses.get(Employee.class, eid);
		if(e!=null)
		{
			ses.delete(e);
			tran.commit();
		}
		else
		{
			System.err.println("Employee can not be deleted since you have enetered invalid emeployee id");
		}
		
		
	}

}



