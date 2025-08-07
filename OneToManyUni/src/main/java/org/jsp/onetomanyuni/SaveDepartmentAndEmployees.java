package org.jsp.onetomanyuni;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.persistence.*;
public class SaveDepartmentAndEmployees 
{
	public static void main(String[] args) 
	{
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
		EntityManager man=fac.createEntityManager();
		EntityTransaction tran=man.getTransaction();
		tran.begin();
		Department d=new Department();
		d.setName("Development");
		d.setLocation("Bangalore");
		
		Employee e1=new Employee();
		e1.setName("Guru");
		e1.setDesg("Senior Developer");
		e1.setSalary(25000);
		
		Employee e2=new Employee();
		e2.setName("Raj");
		e2.setDesg("Junior Developer");
		e2.setSalary(15000);
		
		Employee e3=new Employee();
		e3.setName("Ram");
		e3.setDesg("Team Lead");
		e3.setSalary(35000);
		
		List< Employee>emplist=new ArrayList<Employee>();
		emplist.add(e1);
		emplist.add(e2);
		emplist.add(e3);
		d.setEmps(emplist);
		man.persist(d);
		tran.commit();
		
		
		
	}

}
