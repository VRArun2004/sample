package Controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import Sort.CompareBasedonID;

import model.Employee;
public class EmpController2 implements EmpController1{

	LinkedHashMap<Integer,Employee> db=new LinkedHashMap<>();
	Scanner s=new Scanner(System.in);
	@Override
	public void addEmp() {
		System.out.println("Adding Employees in the DataBase");
		System.out.print("Enter Employee Name : ");
		String name = s.nextLine();
		System.out.print("Enter Employee gender : ");
		char gen = s.next().charAt(0);
		System.out.print("Enter Employee age : ");
		int age = s.nextInt();
		System.out.print("Enter Employee salary :  ");
		double sal = s.nextDouble();
		System.out.print("Enter employee mail : ");
		String mail = s.next();
		System.out.print("Enter employee Mobile Number : ");
		long mob = s.nextLong();

		Employee emp = new Employee(name, gen, age, sal, mail, mob);
		db.put(emp.getEmpId(), emp);
		System.out.println("Employee Added Successfully.");
	}

	@Override
	public void searchEmp() {
		System.out.println("---Searching Employee Based On ID---");
		System.out.print("Enter Employee ID: ");
		int id=s.nextInt();
		
		if(db.containsKey(id)) {
			System.out.println(db.get(id));
		}else {
			//Custom Exception
			System.out.println("Employee Not Found");
		}
		
	}

	@Override
	public void displayEmp() {
		System.out.println("Displaying all the Details of Employees");
		for (Map.Entry<Integer, Employee> e : db.entrySet()) {
			System.out.println(e);
		}
	}

	@Override
	public void removeEmp() {
		System.out.println("Removing Employee from DataBase");
		System.out.print("Enter Employee id : ");
		int id = s.nextInt();

		if (db.containsKey(id)) {
			System.out.println(db.get(id));
			System.out.print("Enter confirm to remove : ");
			String option = s.next();
			if (option.equalsIgnoreCase("confirm")) {
				db.remove(id);
				displayEmp();
			} else {
				System.out.println("Employee Not Removed");
			}
			System.out.println(db.get(id));
		} else {
//			Custom Exception
			System.out.println("Employee Not Found");
		}

	}

	@Override
	public void countEmp() {
		System.out.print("Total no. of Employees in DateBase : ");
		System.out.println(db.size());
		
	}

	@Override
	public void updateEmpSal() {
		System.out.println("Updating the Employee salary");
		System.out.print("Enter Employee Id : ");
		int id = s.nextInt();
		if (db.containsKey(id)) {
			System.out.println(db.get(id));
			System.out.print("Enter Updated Salary : ");
			double sal = s.nextInt();
			db.get(id).setEmpSalary(sal);
			System.out.println(db.get(id));
		} else {
//			Custom Exception
			System.out.println("Employee Not Found");
		}
		
	}

	@Override
	public void sortEmp() {
		
		System.out.println("Sorting Employees Based On Id");

		List<Map.Entry<Integer, Employee>> list = new ArrayList<Map.Entry<Integer, Employee>>(db.entrySet());
		Collections.sort(list, new CompareBasedonID());

		for (Entry<Integer, Employee> e : list) {
			System.out.println(e);
		}
	}

}
