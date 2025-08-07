package org.jsp.hibernateprojjpa;
import java.util.List;

import javax.persistence.*;
public class FindAllMerchantsBySQL {
	public static void main(String[] args) {
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
  		EntityManager man=fac.createEntityManager();
  		Query q=man.createNativeQuery("select * from Merchant",Merchant.class);
 
  		List<Merchant>lm=q.getResultList();
  		if(lm.size()>0)
  		{
  			for (Merchant mer : lm) {
  				System.out.println(mer);
				
			}
  		}
  		else
  		{
  			System.err.println("No Merchant found");
  		}
	}

}
