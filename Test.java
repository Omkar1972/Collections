import java.util.ArrayList;
import java.util.Collections;

public class Test {

	public static void main(String[] args) {
		
		ArrayList<String> al=new ArrayList<String>();
		
		al.add("Red");
		al.add("Green");
		al.add("White");
		al.add("Black");
		al.add("Blue");
		
		System.out.println("ArrayList 1 "+al);
		
		Collections.addAll(al, "Orange","Yellow");
		
		System.out.println();
		System.out.println("After Adding Elements:- "+al);
		
		
		

		
	}

}
