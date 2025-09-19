package com.sriniit.setprogs;

import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetDemo {
	public static void main(String[] args) {
		SortedSet<Integer> ss = new TreeSet<>();
		//for (int i = 10; i <= 20; i++)
		ss.add(10);
		ss.add(30);
		ss.add(25);
		ss.add(15);
		ss.add(1);
			//ss.add(i);
		System.out.println(ss);
		System.out.println(ss.first());// 10
		System.out.println(ss.last());// 20
		System.out.println(ss.headSet(16));// [10, 11, 12, 13, 14, 15]
		System.out.println(ss.tailSet(18));// [18, 19, 20]
		System.out.println(ss.subSet(12, 17));// [12, 13, 14, 15, 16]
		System.out.println(ss.comparator());// null
	}
}