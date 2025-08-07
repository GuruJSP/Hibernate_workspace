package org.jsp.hibernateproject;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Test {
	public static void main(String[] args) 
	{
		Configuration conf=new Configuration();
		conf.configure();//Loading 
		SessionFactory sef=conf.buildSessionFactory();//Validate 
	   System.out.println(sef);
		
	}

}
