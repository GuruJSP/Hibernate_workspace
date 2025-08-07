package org.jsp.onetomanyuni;
import java.util.List;
import java.util.Scanner;

import javax.persistence.*;
public class FindEmployeesByDepartmentId 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Department id to find Employees");
		int did=sc.nextInt();
		
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
		EntityManager man=fac.createEntityManager();
		Query q=man.createQuery("select d.emps from Department d where d.id=?1");
		q.setParameter(1, did);
		List<Employee>le=q.getResultList();
		if(le.size()>0)
		{
			for (Employee emp : le) {
				System.out.println(emp);
				
			}
		}
		else
		{
			System.out.println("No Result Found");
		}
		
		
		
	}

}
