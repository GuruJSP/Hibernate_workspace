package org.jsp.hibernateprojjpa;
import java.util.Scanner;

import javax.persistence.*;
public class UpdateMerchantByFectching {
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Merchant id to update");
		int id=sc.nextInt();
		
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
		EntityManager man=fac.createEntityManager();
		EntityTransaction tran=man.getTransaction();
		tran.begin();
		Merchant m=man.find(Merchant.class, id);
		if(m!=null)
		{
			m.setName("Vijay");
			m.setGst_number("XYZ1234");
			tran.commit();
		}
		else
		{
			System.err.println("No merchant found ");
		}
		
		
	}

}
