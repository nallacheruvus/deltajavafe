package com.sa.ser;

import java.util.stream.IntStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class MnClsC {
    public static void main(String[] args) {
    	Map<Integer, String> map=new HashMap<Integer, String>();
    	Integer[] arr1= {1,2,3};
    	String[] arr2= {"Ahead","Bhead","Chead"};
    	for (int i = 0; i < arr2.length; i++) {
			map.put(arr1[i], arr2[i]);
		}
    	Iterator itr=map.entrySet().iterator();
    	while(itr.hasNext()) {
    		map.put(21, "DHead");
    		System.out.println(itr.next());
    	}        
    }

	private static void methA() {
		///Used to debug the lambda expression
    	//*Not to add break points within the body of lambda
		var aa=IntStream.rangeClosed(1, 10)
        .peek(n->System.out.println("Before "+n))
        .map(i->i*i)
        .peek(n->System.out.println("After "+n))
        .sum();
        System.out.println(aa);
	}
}
