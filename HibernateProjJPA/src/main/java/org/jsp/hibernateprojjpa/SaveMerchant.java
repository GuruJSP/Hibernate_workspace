package org.jsp.hibernateprojjpa;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class SaveMerchant 
{
	
	public static void main(String[] args) 
	{
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
		EntityManager man=fac.createEntityManager();
		EntityTransaction tran=man.getTransaction();
		tran.begin();
		Merchant m=new Merchant();
		m.setName("Prashant");
		m.setPhone(9483663885l);
		m.setGst_number("ABCD1234");
		m.setEmail("prashant@gmail.com");
		m.setPassword("prashant1234");
		man.persist(m);
		tran.commit();
		
	}

}
