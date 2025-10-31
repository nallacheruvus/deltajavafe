package com.sat.blq;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

import com.sa.db.Prods;

public class MnClsSec {

	public static void main(String[] args) {
		BlockingQueue<Prods> bQ=new ArrayBlockingQueue<Prods>(10);
		BlockingQueueProducerProd prod=new BlockingQueueProducerProd(bQ);
		BlockingQueueConsumerProd cons=new BlockingQueueConsumerProd(bQ);
		new Thread(prod).start();
		new Thread(cons).start();

	}

}
