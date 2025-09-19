package com.sriniit.opps.progs;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

class Student1 {
    private int id;
    private String name;

    public Student1(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student1 employee = (Student1) obj;
        return id == employee.id; // Logical equality based on 'id'
    }
    
    @Override
    public int hashCode() {
    	
    	return Objects.hash(id);
    }
    
    

}
public class HashCodeEqualsContract {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student1 st1=new Student1(101, "Srini");
		Student1 st2=new Student1(101, "Srini");
		
		
		System.out.println(st1==st2);
		System.out.println(st1.equals(st2));
		
		Set<Student1> student=new HashSet<>();
		
		student.add(st1);
		student.add(st2);
		
		System.out.println(student.size());
		
		
		// 3. Using HashMap (USES hashCode/equals on the Key)
	    Map<Student1, String> studentMap = new HashMap<>();
	    studentMap.put(st1, "First Object");
	    studentMap.put(st2, "Second Object"); // This will replace the value for the key st1
	    System.out.println("HashMap size: " + studentMap.size()); // 1 ✅
	    System.out.println("Value for key: " + studentMap.get(st1)); // "Second Object"
		
		

	}

}
