package org.jsp.onetomanyuni;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class FindDepartmentById {
	public static void main(String[] args) 
	{
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
		EntityManager man=fac.createEntityManager();
		Department d=man.find(Department.class, 1);
		if(d!=null)
		{
			System.out.println(d.getEmps());
		}
		else
		{
			System.out.println("No Data Found");
		}
	}

}
