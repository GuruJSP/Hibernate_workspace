package org.jsp.hibernateproject;
import java.io.Serializable;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class TestCFG 
{
	
	public static void main(String[] args) 
	{
		Configuration conf=new Configuration();
		conf.configure();//Loading 
		SessionFactory sef=conf.buildSessionFactory();//Validate 
		Session ses=sef.openSession();
		Transaction tran=ses.getTransaction();
		tran.begin();
		Employee e=new Employee();//
		e.setName("Ram");
		e.setPhone(9483663856L);
		e.setEmail("ram@gmail.com");
		e.setPassword("ram1234");
		e.setSalary(27000);
		int eid=(Integer) ses.save(e);
		System.out.println("Employee is saved with an id "+eid);
		tran.commit();
		
		
	}

}









