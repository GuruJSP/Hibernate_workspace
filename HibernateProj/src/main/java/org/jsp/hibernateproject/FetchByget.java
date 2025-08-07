package org.jsp.hibernateproject;

import org.hibernate.ObjectNotFoundException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class FetchByget 
{
	
public static void main(String[] args) 
  {
	Configuration conf=new Configuration();
	conf.configure();//Loading 
	SessionFactory sef=conf.buildSessionFactory();//Validate 
	Session ses=sef.openSession();
	try {
		Employee e=ses.load(Employee.class, 3);
		System.out.println(e);
	} catch (ObjectNotFoundException e)
	{
		System.err.println("Employee Not Found Since id is invalid");
		
	}
	
   }
}





