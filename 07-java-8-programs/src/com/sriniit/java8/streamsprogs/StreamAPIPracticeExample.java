package com.sriniit.java8.streamsprogs;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

class Employee2
{
	int id;
    String name;
    int age;
    String gender;
    String department;
    int yearOfJoining;
    double salary;
    
    public Employee2(int id, String name, int age, String gender, String department, int yearOfJoining, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.department = department;
		this.yearOfJoining = yearOfJoining;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public int getYearOfJoining() {
		return yearOfJoining;
	}

	public void setYearOfJoining(int yearOfJoining) {
		this.yearOfJoining = yearOfJoining;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
    
    
    
    
	
}


public class StreamAPIPracticeExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		List<Employee2> employeeList = new ArrayList<Employee2>();
        
		employeeList.add(new Employee2(1, "Jhansi", 32, "Female", "HR", 2011, 25000.0));
		employeeList.add(new Employee2(2, "Smith", 25, "Male", "Sales", 2015, 13500.0));
		employeeList.add(new Employee2(3, "David", 29, "Male", "Infrastructure", 2012, 18000.0));
		employeeList.add(new Employee2(4, "Orlen", 28, "Male", "Development", 2014, 32500.0));
		employeeList.add(new Employee2(5, "Charles", 27, "Male", "HR", 2013, 22700.0));
		employeeList.add(new Employee2(6, "Cathy", 43, "Male", "Security", 2016, 10500.0));
		employeeList.add(new Employee2(7, "Ramesh", 35, "Male", "Finance", 2010, 27000.0));
		employeeList.add(new Employee2(8, "Suresh", 31, "Male", "Development", 2015, 34500.0));
		employeeList.add(new Employee2(9, "Gita", 24, "Female", "Sales", 2016, 11500.0));
		employeeList.add(new Employee2(10, "Mahesh", 38, "Male", "Security", 2015, 11000.5));
		employeeList.add(new Employee2(11, "Gouri", 27, "Female", "Infrastructure", 2014, 15700.0));
		employeeList.add(new Employee2(12, "Nithin", 25, "Male", "Development", 2016, 28200.0));
		employeeList.add(new Employee2(13, "Swathi", 27, "Female", "Finance", 2013, 21300.0));
		employeeList.add(new Employee2(14, "Buttler", 24, "Male", "Sales", 2017, 10700.5));
		employeeList.add(new Employee2(15, "Ashok", 23, "Male", "Infrastructure", 2018, 12700.0));
		employeeList.add(new Employee2(16, "Sanvi", 26, "Female", "Development", 2015, 28900.0));
		
		
		
		

			//1)  How many male and female employees are there in the organization ?
				Map<String, Long> map1 = employeeList.stream()
				.collect(Collectors.groupingBy(Employee2::getGender,Collectors.counting()));
				System.out.println(map1);
				
			//System.out.println(employeeList.stream().collect(Collectors.groupingBy(Employee2::getGender, Collectors.counting())));

		
			//2) Print the name of all departments in the organization ?

		employeeList.stream().map(Employee2::getDepartment).distinct().forEach(name -> System.out.println(name));
		
		
		// 3) What is the average age of male and female employees ?

				Map<String, Double> map = employeeList.stream()
					.collect(Collectors.groupingBy(Employee2::getGender, Collectors.averagingInt(Employee2::getAge)));
				System.out.println(map);
			
					

		//4. Get the details of highest paid employee in the organization ?

				Optional<Employee2> optional = employeeList.stream()
					.collect(Collectors.maxBy(Comparator.comparingDouble(Employee2::getSalary)));
				
				if(optional.isPresent()) {
					Employee2 employee = optional.get();
					System.out.println(employee);
				}

				

		//5. Get the names of all employees who have joined after 2015 ?

				employeeList.stream()
					.filter(e -> e.yearOfJoining > 2015)
					.map(e -> e.name)
					.forEach(name -> System.out.println(name));
				
				//6. Count the number of employees in each department ?

						Map<String, Long> map2 = employeeList.stream()
													.collect(Collectors.groupingBy(Employee2::getDepartment, Collectors.counting()));
							System.out.println(map2);

				//7. What is the average salary of each department ?

							Map<String, Double> map4 = employeeList.stream()
								.collect(Collectors.groupingBy(Employee2::getDepartment, Collectors.averagingDouble(Employee2::getSalary)));
							System.out.println(map);

			//	8. Get the details of youngest male employee in the Development department ?

					Optional<Employee2> optional2 = employeeList.stream()
							.filter(e -> e.getGender().equals("Male") && e.getDepartment().equals("Development"))
							.min(Comparator.comparing(Employee2::getAge));
						
						if(optional.isPresent()) {
							System.out.println(optional.get());
						}

			//	9. Who has the most working experience in the organization ?

						Optional<Employee2> optional1 = employeeList.stream()
							.collect(Collectors.minBy(Comparator.comparing(Employee2::getYearOfJoining)));
							
						if(optional1.isPresent()) {
							System.out.println(optional1.get());
						}

			//	10. How many male and female employees are there in the Sales team ?

						Map<String, Long> map3 = employeeList.stream()
													.filter(e -> e.getDepartment().equals("Sales"))
													.collect(Collectors.groupingBy(Employee2::getGender, Collectors.counting()));
							
						System.out.println(map3);
						
						
//			11.  What is the average salary of male and female employees ?
//			12. List down the names of all employees in each department ?
//			13.  What is the average salary and total salary of the whole organization ?
//			14.  Separate the employees who are younger or equal to 25 years from those employees who are older than 25 years ?
//			15.  Who is the oldest employee in the organization?
		
		
		
		

	}

}
