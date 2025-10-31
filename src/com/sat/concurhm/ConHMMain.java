package com.sat.concurhm;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

public class ConHMMain {
	public static void main(String[] args) {
		ConcurrentHashMap<Integer, String> conHm=new ConcurrentHashMap<Integer, String>();
		Integer[] arr1= {1,2,3,4,5};
    	String[] arr2= {"Ahead","Bhead","Chead","Dhead","Ehead"};
    	for (int i = 0; i < arr2.length; i++) {
			conHm.put(arr1[i], arr2[i]);
		}
    	Iterator itr=conHm.entrySet().iterator();
    	while(itr.hasNext()) {
    		conHm.put(21, "New Head");
    		conHm.put(22, "New Head A");
    		conHm.put(23, "New Head B");
    		System.out.println(itr.next());
    	}
	}
}
