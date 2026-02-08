package List;
import java.util.ArrayList;

public class ArrayListJava {

	public static void main(String[] args) {
		ArrayList<String> obj1 = new ArrayList<String>();
		
		obj1.add("Sellenium");
		obj1.add("QTP");
		obj1.add("Postman");
		obj1.add("JMeter");
		obj1.add("Appium");
		
		int ListSize = obj1.size();		
		
		// To get Specific WElement
		String outPut = obj1.get(2);
		System.out.println("Element is : " + outPut);
		
		// Getting all elements
		System.out.println("Elements are : " + obj1);
		
		// Using For Loop
		for(int i=0; i<ListSize; i++) {
			System.out.println("Elements in ArrayList  : " + obj1.get(i));
		}
		System.out.println("============================");
		
		// Using For Each Loop
		for(String s : obj1) {
			System.out.println("Element is : " + s);
		}
			

	}

}
