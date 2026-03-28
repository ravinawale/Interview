package code;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class ReverseTheElementsInList {
	
	public static void main(String args[]) {
		LinkedList<Integer> srcLst = new LinkedList<>();
		srcLst.add(1);
		srcLst.add(2);
		srcLst.add(3);

		System.out.println(srcLst);
		System.out.println(reverse(srcLst));
		
		List<String> list = new ArrayList<>(
	            Arrays.asList("PLATFORM", "LEARNING",  "BEST", "THE", "IS", "GFG"));
		
		System.out.println(list);
		Collections.reverse(list);
		System.out.println(list);
	}
	
	public static LinkedList<Integer> reverse(LinkedList<Integer> srcLst) {
		LinkedList<Integer> reversedList = new LinkedList<>();
		srcLst.descendingIterator().forEachRemaining(reversedList::add);
		return reversedList;
	}
	
	public static void reverse(List list) {
		int size = list.size();
		int mid = size>>1;
		for (int i = 0,j = size-1; i < mid; i++, j--) {
			swap(list,i,j);
		}
	}
	
	public static void swap(List<String> lst, int i, int j) {
		lst.set(i, lst.set(j, lst.get(i)));
    }
	
	public static void reverseList(List list) {
		ListIterator fwd = list.listIterator();
		ListIterator rev = list.listIterator(list.size());
		int mid = list.size()>>1;
		for (int i = 0;i < mid; i++) {
			Object temp = fwd.next();
			fwd.set(rev.previous());
			rev.set(temp);
		}
	}
}
