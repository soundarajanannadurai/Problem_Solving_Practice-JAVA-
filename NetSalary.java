package com.selfappln;
import java.util.Scanner;
public class NetSalary {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter basic salary:");
		double basicSalary=scan.nextDouble();
		System.out.println("Enter income tax:");
		double tax=scan.nextDouble();
		double DA=0.7*basicSalary;
		double HRA=0.07*basicSalary;
		double MA=0.02*basicSalary;
		double TA=0.04*basicSalary;
		double PF=0.12*basicSalary;
		double netSalary=(basicSalary+DA+HRA+MA+TA)-PF-tax;
		System.out.println("Salary: "+netSalary);
		scan.close();
	}
}
