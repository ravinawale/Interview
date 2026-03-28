package code.scenario;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class ThreadDemo{
	
	Map<Integer,Integer> map = new HashMap<Integer,Integer>();
	List<Integer> items = Arrays.asList(1,2,3,1,2);
	AtomicInteger count= new AtomicInteger(0);
	
	public static void main(String args[]) {
		ThreadDemo t = new ThreadDemo();
		//t.putEle(t.map);
		System.out.println(t.map);
		
		Thread t1 = new Thread(new Runnable() {
			@Override
			public void run() {
				t.putEle(t.map);
			}
		},"T1");
		
		Thread t2 = new Thread(new Runnable() {
			@Override
			public void run() {
				t.putEle(t.map);
			}
		},"T2");
		
		t1.start();
		t2.start();
		
	}
	
	public void putEle(Map<Integer,Integer> _map) {
		Map<Integer,Integer> tempMap = _map;
		
		while (count.intValue() < items.size()-1) {
			System.out.println(Thread.currentThread().getName() + " - " + count);
			synchronized (tempMap) {
				if (tempMap.containsKey(count.intValue())) {
					tempMap.put(count.intValue(), tempMap.get(count.intValue()) + 1);
				} else {
					tempMap.put(count.intValue(), 1);
				}
			}
			count.incrementAndGet();
		}
	}
}