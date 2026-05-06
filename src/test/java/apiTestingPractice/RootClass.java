package apiTestingPractice;

import java.util.ArrayList;
import java.util.List;

public class RootClass {

		private EmployeeClass employee ;
	 private List<Projects> projects ;
	 private Address address  ;
	 
	 public RootClass() {}
	 public EmployeeClass getEmployee() {
		 return employee;
	 }
	 public void setEmployee(EmployeeClass employee) {
		 this.employee = employee;
	 }
	 public List<Projects> getProjects() {
		 return projects;
	 }
	 public void setProjects(List<Projects> projects) {
		 this.projects = projects;
	 }
	 public Address getAddress() {
		 return address;
	 }
	 public void setAddress(Address address) {
		 this.address = address;
	 }
}
