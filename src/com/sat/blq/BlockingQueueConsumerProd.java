package com.sat.blq;

import java.util.concurrent.BlockingQueue;

import com.sa.db.DbHelp;
import com.sa.db.Prods;

public class BlockingQueueConsumerProd implements Runnable {
	protected BlockingQueue<Prods> bQueueCons;
	protected DbHelp dh=new DbHelp();
	
	public BlockingQueueConsumerProd(BlockingQueue<Prods> b) {
		// TODO Auto-generated constructor stub
		this.bQueueCons=b;
	}
	
	@Override
	public void run() {
		for (int i = 0; i < dh.prList().size(); i++) {
			try {
				Object a=bQueueCons.take();
				System.out.println(a);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

}
