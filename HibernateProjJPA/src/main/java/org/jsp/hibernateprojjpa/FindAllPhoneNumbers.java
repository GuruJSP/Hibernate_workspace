package org.jsp.hibernateprojjpa;
import java.util.List;

import javax.persistence.*;
public class FindAllPhoneNumbers 
{
      public static void main(String[] args) {
    	  EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
  		EntityManager man=fac.createEntityManager();
  		Query q=man.createQuery("select m.phone from Merchant m");
  		List<Long> lp= q.getResultList();
  		if(lp.size()>0)
  		{
  			for (Long lo : lp) {
  				System.out.println(lo);
				
			}
  		}
  		else
  		{
  			System.out.println("No Phone Numbers ");
  		}
  		
	
}
}
