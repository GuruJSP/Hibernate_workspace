package org.jsp.merchantproduct.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.merchantproduct.dto.Merchant;

public class MerchantDao 
{
	EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
	EntityManager man=fac.createEntityManager();
	

	public Merchant saveMerchant(Merchant m)
	{
		EntityTransaction tran=man.getTransaction();
		tran.begin();
		man.persist(m);
		tran.commit();
		return m;
		
		
	}

}
