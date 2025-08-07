package org.jsp.hibernateproject;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class FetchByUpdate 
{
	public static void main(String[] args)
	{
		Configuration conf=new Configuration();
		conf.configure();//Loading 
		SessionFactory sef=conf.buildSessionFactory();//Validate 
		Session ses=sef.openSession();
		Transaction tran=ses.getTransaction();
		tran.begin();
		Employee e=new Employee();//Transient
		e.setId(7);
		e.setName("Charan");                        
		e.setEmail("Charan@gmail.com");
		e.setPassword("charan1234");
		e.setPhone(9483668999l);
		e.setSalary(27000);
		
		ses.saveOrUpdate(e);
		tran.commit();
		
		
		
	}

}
