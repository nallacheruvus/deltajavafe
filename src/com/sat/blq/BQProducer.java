package com.sat.blq;

import java.util.concurrent.BlockingQueue;

public class BQProducer implements Runnable {
	protected BlockingQueue<String> bQueue;
	
	public BQProducer(BlockingQueue<String> b) {
		this.bQueue=b;
	}

	@Override
	public void run() {
		try {
			Thread.sleep(5000);
			bQueue.put("Good morning");
			Thread.sleep(3000);
			bQueue.put("Good afternoon");
			Thread.sleep(1000);
			bQueue.put("Good Evening");
			Thread.sleep(500);
			bQueue.put("Good Night");
		}catch(InterruptedException e) {
			System.out.println(e);
		}
	}
}
