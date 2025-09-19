package com.sriniit.listprogs;

import java.util.Vector;

public class VectorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Vector v=new Vector();
		
		v.add("Srini");
		v.add(10);
		v.add(null);
		v.add("Srini");
		v.add(10f);
		v.add(20.567);
		v.add(true);		
		System.out.println(v);		
		v.remove(3);
	}

}
