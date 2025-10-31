package com.appln;
import java.util.*;

class asn{
	static String com="Soundar";
	static int profit=100000;
	static int tax=10;
	String name;
	int age;
	int salary;
	int persent;
	int tax_pay;
	int Pshare;
	asn(String name,int age,int salary,int persent){
		this.name=name;
		this.age=age;
		this.salary=salary;
		this.persent=persent;
		Cal_tax();
		Cal_share();
	}
	
	void Cal_tax() {
		tax_pay=(salary*tax)/100;
	}
	
	void Cal_share() {
		Pshare=(profit*persent)/100;
	}
	
	void display() {
		System.out.println("Company name: "+com);
		System.out.println("Employee name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Salary"+salary);
		System.out.println("Tax to pay: "+tax_pay);
		System.out.println("Profit share persentage: "+persent);
		System.out.println("Profit share amount"+Pshare);
	}
}

public class EmployeeDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		scan.nextLine();
		asn[] list=new asn[n];
		for(int i=0;i<n;i++) {
			System.out.println("Enter emp "+(i+1)+" details");
			System.out.println("Enter name ");
			String na=scan.next();
			System.out.println("Enter age: ");
			int ag=scan.nextInt();
			System.out.println("Enter salary: ");
			int sa=scan.nextInt();
			System.out.println("Enter Profit share percentage: ");
			int pe=scan.nextInt();
			scan.nextLine();
			list[i]=new asn(na,ag,sa,pe);
		}
		
		System.out.println("-----------Employee Details-----------");
		for(int i=0;i<n;i++) {
			list[i].display();
		}
	}

}
