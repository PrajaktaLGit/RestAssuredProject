package apiTestingPractice;

import java.util.ArrayList;
import java.util.List;

public class testJSonArraysinPojo {
	/*
	 * how to create pojo classes for json arrays --like this {
  "employee": {
    "name": "John",
    "id": 123
  },
  "projects": [
    {
      "name": "API Automation",
      "duration": 6
    },
    {
      "name": "UI Automation",
      "duration": 3
    }
  ],
  "address": {
    "city": "HYD",
    "details": {
      "street": "Ameerpet",
      "zip": "500016"
    }
  }
}
	 */

	public void sendGetRequest() {
	RootClass rootClass = new RootClass();
	EmployeeClass emp = new EmployeeClass();
	emp.setId(123);
	emp.setName("John");
	
	rootClass.setEmployee(emp);
	
	Projects p1= new Projects();
	p1.setDuration(6);
	p1.setName("API Automation");
	
	
	Projects p2= new Projects();
	p2.setDuration(3);
	p1.setName("UI Automation");
	
	List<Projects> projectList = new ArrayList<>(); //JSon array converts to list 
	//JSON arrays using List of objects in Java, where each object maps to a POJO class
	
	rootClass.setProjects(projectList);
	
	Address address = new Address();
	address.setCity("HYD");
	
	Details details = new Details();
	
	details.setStreet("Ameerpet");
	details.setZip("500016");
	
	address.setDetails(details);
	
	rootClass.setAddress(address);
	
	}
}
