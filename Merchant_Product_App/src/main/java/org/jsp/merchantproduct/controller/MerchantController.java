package org.jsp.merchantproduct.controller;

import java.util.Scanner;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.jsp.merchantproduct.dao.MerchantDao;
import org.jsp.merchantproduct.dto.Merchant;

public class MerchantController
{
	
	static Scanner sc=new Scanner(System.in);
	static MerchantDao mdao=new MerchantDao();
	
	
	public static void main(String[] args) 
	{
		System.out.println("Enter the choice");
		System.out.println("1.Save Merchant");
		System.out.println("2.Update Merchant");
		
		System.out.println("3.Find Merchant by id");
		System.out.println("4.Verify Merchant by emailid and Password");
		System.out.println("5.Verify Merchant by phone and password");
		System.out.println("6.Add Product");
		System.out.println("7.Update Product ");
		System.out.println("1.Save Merchant");
		System.out.println("1.Save Merchant");
		System.out.println("1.Save Merchant");
		int choice=sc.nextInt();
		
		switch (choice) {
		case 1:saveMerchant();
			
			break;

		default:
			break;
		}
		
		
	}

	private static void saveMerchant() 
	{
		System.out.println("Enter Merchant name");
		System.out.println("Enter Merchant phone");
		System.out.println("Enter Merchant email");
		System.out.println("Enter Merchant password");
		System.out.println("Enter Merchant gst_num");
		Merchant m=new Merchant();
		m.setName(sc.next());
		m.setPhone(sc.nextLong());
		m.setEmail(sc.next());
		m.setPassword(sc.next());
		m.setGst_num(sc.next());
		Merchant msave=mdao.saveMerchant(m);
		System.out.println("Merchant is saved with id "+msave.getId());
	}

}
