package com.sat.blq;

import java.util.concurrent.BlockingQueue;

public class BQConsumer implements Runnable {
	protected BlockingQueue<String> bloQueue;

	public BQConsumer(BlockingQueue<String> b) {
		this.bloQueue=b;
	}
	@Override
	public void run() {
		try {
			System.out.println(bloQueue.take());
			System.out.println(bloQueue.take());
			System.out.println(bloQueue.take());
			System.out.println(bloQueue.take());
		}catch(InterruptedException e) {
			System.out.println(e);
		}
	}
}
