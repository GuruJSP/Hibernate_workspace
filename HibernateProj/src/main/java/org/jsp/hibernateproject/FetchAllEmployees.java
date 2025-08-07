package org.jsp.hibernateproject;
import java.util.List;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
public class FetchAllEmployees 
{
	public static void main(String[] args) 
	{
		Configuration conf=new Configuration();
		conf.configure();
		SessionFactory sef=conf.buildSessionFactory();
		Session ses=sef.openSession();
		Query<Employee> q=ses.createQuery("select e from Employee e");
		List<Employee> emplist =q.getResultList();
		System.out.println(emplist);
		
		
		
	}

}
