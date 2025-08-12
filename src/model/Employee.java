package model;

import java.util.Objects;

public class Employee {
  private  int empId;
  private String empName;
  private char empGender;
  private int empAge;
  private double empSalary;
  private String empMail;
  private long empMobile;
  static int id=500;
public Employee( String empName, char empGender, int empAge, double empSalary, String empMail, long empMobile) {
	this.empName = empName;
	this.empGender = empGender;
	this.empAge = empAge;
	this.empSalary = empSalary;
	this.empMail = empMail;
	this.empMobile = empMobile;
	empId=(++id);
}

public int getEmpId() {
	return empId;
}

public void setEmpId(int empId) {
	this.empId = empId;
}

public String getEmpName() {
	return empName;
}

public void setEmpName(String empName) {
	this.empName = empName;
}

public char getEmpGender() {
	return empGender;
}

public void setEmpGender(char empGender) {
	this.empGender = empGender;
}

public int getEmpAge() {
	return empAge;
}

public void setEmpAge(int empAge) {
	this.empAge = empAge;
}

public double getEmpSalary() {
	return empSalary;
}

public void setEmpSalary(double empSalary) {
	this.empSalary = empSalary;
}

public String getEmpMail() {
	return empMail;
}

public void setEmpMail(String empMail) {
	this.empMail = empMail;
}

public long getEmobile() {
	return empMobile;
}

public void setEmobile(long empMobile) {
	this.empMobile = empMobile;
}

@Override
public int hashCode() {
	return Objects.hash(empId);
}

@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Employee other = (Employee) obj;
	return empId==other.empId;
}

@Override
public String toString() {
	return "Employee [empId=" + empId + ", empName=" + empName + ", empGender=" + empGender + ", empAge=" + empAge
			+ ", empSalary=" + empSalary + ", empMail=" + empMail + ", empMobile=" + empMobile + "]";
}

}