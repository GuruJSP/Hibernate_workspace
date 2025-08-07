package org.jsp.hibernateprojjpa;
import javax.persistence.*;
public class UpdateByMerge 
{
	public static void main(String[] args)
	{
		
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
		EntityManager man=fac.createEntityManager();
		EntityTransaction tran=man.getTransaction();
		tran.begin();
		Merchant m=new Merchant();
		m.setId(51);
		m.setName("Harish");
		m.setEmail("harish@gmail.com");
		man.merge(m);
		tran.commit();
		
		
		
		
	}

}
