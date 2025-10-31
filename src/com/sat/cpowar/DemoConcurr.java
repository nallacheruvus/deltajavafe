package com.sat.cpowar;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class DemoConcurr extends Thread {
	static CopyOnWriteArrayList<String> l = new CopyOnWriteArrayList<String>();
	static String[] arr = { "Physics", "Nuclear Physics", "Bio Physics", "Nano Physics", "Quantum Electro Dynamics" };

	@Override
	public void run() {
		l.add("Genetics And Microbiology");
	}

	public static void main(String[] args) {
		try {
			for (int i = 0; i < arr.length; i++) {
				l.add(arr[i]);
			}
			DemoConcurr con = new DemoConcurr();
			con.start();
			Thread.sleep(5000);
			Iterator itr = l.iterator();
			while (itr.hasNext()) {
				String s = (String) itr.next();
				System.out.println(s);
				Thread.sleep(5000);
			}
			System.out.println(l);
		} catch (InterruptedException e) {
			System.out.println(e);
		}
	}

}
