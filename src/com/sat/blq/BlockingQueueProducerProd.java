package com.sat.blq;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;

import com.sa.db.DbHelp;
import com.sa.db.Prods;

public class BlockingQueueProducerProd implements Runnable {
	protected BlockingQueue<Prods> bQueueProd;
	protected DbHelp dh=new DbHelp();

	public BlockingQueueProducerProd(BlockingQueue<Prods> b) {
		this.bQueueProd=b;
	}

	@Override
	public void run() {
		try {
			List<Prods> li=dh.prList();
			Iterator itr=li.iterator();
			while(itr.hasNext()) {
				Thread.sleep(5000);
				Prods p=(Prods)itr.next();
				bQueueProd.put(p);
			}
		}catch(InterruptedException e) {
			System.out.println(e);
		}
	}
}
