package View;

import Controller.EmpController1;
import Controller.EmpController2;
public class EmployeeView {
	public static void main(String[] args) {
		EmpController1 emp = new EmpController2();
		emp.addEmp();
		System.out.println();
		emp.addEmp();
		System.out.println();
		System.out.println();
		emp.displayEmp();
	}
}
