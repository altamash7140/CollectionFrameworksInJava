package List;
import java.util.LinkedList;
public class LinkedList_java {

	public static void main(String[] args) {
		LinkedList<Comparable> l = new LinkedList<Comparable>();
		
		l.add(100);
		l.add("Welcome");
		l.add(15.5);
		l.add('A');
		l.add(true);
		
		System.out.println(l);
		System.out.println("Number of elements in linked list : " + l.size());
		l.remove(1);
		System.out.println("After removing element from linked list : " + l);
		l.add("Python");
		System.out.println("After insertion of element from linked list : " + l);
		System.out.println(l.get(2));
		l.set(2, "C#");
		System.out.println("After replacing element : " + l);
		
		System.out.println(l.contains("C#"));
		System.out.println(l.contains("C++"));
		System.out.println(l.isEmpty());
		
		
		System.out.println("Reading Elements using For Loop..........");
		for(int i=0; i<l.size(); i++) {
			System.out.println(l.get(i));
		}
		
		
//		System.out.println("Reading Elements using For Each Loop.........");
//		for(object e : l) {
//			System.out.println(e);
//		}

	}

}
