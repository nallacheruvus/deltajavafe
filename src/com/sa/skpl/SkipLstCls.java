package com.sa.skpl;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.stream.Collectors;

public class SkipLstCls {
	public static void main(String[] args) throws InterruptedException {
		Integer[] arr1= {1,2,3,4,5,6,7,8,9,10};
		Object[] arr2=Arrays.asList(arr1).stream().map(n->Math.sqrt(n)).collect(Collectors.toList()).toArray();
		ConcurrentNavigableMap<Integer, Double> cnm=new ConcurrentSkipListMap<>();
		for (int i = 0; i < arr2.length; i++) {
			cnm.put(arr1[i], Double.valueOf(arr2[i].toString()));
		}
//		System.out.println(cnm.ceilingEntry(2));
		NavigableSet ns=cnm.descendingKeySet();
		Iterator itr=ns.iterator();
		while(itr.hasNext()) {
			Integer ii=(Integer)itr.next();
			System.out.println(ii+" "+cnm.get(ii));
		}
		System.out.println(cnm.firstEntry());
		System.out.println(cnm.lastEntry());
		System.out.println("*".repeat(50));
		System.out.println(cnm.pollFirstEntry());
		System.out.println(cnm.pollLastEntry());
//		System.out.println(cnm);
		System.out.println("*".repeat(50));
		System.out.println(cnm.firstEntry());
		Thread.sleep(100000);
		System.out.println(cnm.lastEntry());
		System.out.println("*".repeat(50));
		System.out.println(cnm.higherKey(3));
	}
}
