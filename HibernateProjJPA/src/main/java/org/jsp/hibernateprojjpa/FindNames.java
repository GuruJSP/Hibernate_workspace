package org.jsp.hibernateprojjpa;
import java.util.List;

import javax.persistence.*;
public class FindNames {
	public static void main(String[] args) {
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
  		EntityManager man=fac.createEntityManager();
  		Query q=man.createNamedQuery("findNames");
  		List<String> ln=q.getResultList();
  		if(ln.size()>0)
  		{
  			for (String str : ln) {
  				System.out.println(str);
				
			}
  		}
  		else
  		{
  			System.err.println("No Merchant names found");
  		}
  		
  		
	}

}
