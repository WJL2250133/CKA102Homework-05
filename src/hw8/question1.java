package hw8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.math.BigInteger;

public class question1 {
	public static void main(String[] args) {
		List <Object> list = new ArrayList <Object>();
		list.add(100);
		list.add(3.14);
		list.add(21L);
		list.add((short)100);
		list.add(5.1);
		list.add("Kitty");
		list.add(100);
		Object e = new Object();
		list.add(e);
		list.add("Snoopy");
		BigInteger b = new BigInteger("1000");
		list.add(b);
		for(int i = 0 ; i < list.size(); i++) {
			System.out.println(list.get(i));
		}
		Iterator <Object> i = list.iterator();
		while(i.hasNext()){
			System.out.println(i.next());
		}
		System.out.println();
		for(Object o : list) {
			System.out.println(o);
		}
		list.clear();
		System.out.println("______________________");
		for(Object o : list) {
			System.out.println(o);
		}
		System.out.println("______________________");
		for(int j = 0 ; j < list.size(); j++) {
			System.out.println(list.get(j));
		}
	}
}
