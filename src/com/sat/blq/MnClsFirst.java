package com.sat.blq;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class MnClsFirst {

	public static void main(String[] args) {
		//copilot cli
		BlockingQueue<String> bq=new ArrayBlockingQueue<String>(5);
		BQProducer prod=new BQProducer(bq);
		BQConsumer cons=new BQConsumer(bq);
		new Thread(prod).start();
		new Thread(cons).start();
	}

}
