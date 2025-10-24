import java.util.*;  
public class Test1 {  
	
    public static void main(String a[]){  
    	
        ArrayList<Integer> al = new ArrayList<Integer>(); 
        
        al.add(46);  
        al.add(67);  
        al.add(24);  
        al.add(16);  
        al.add(8);  
        al.add(12);  
        
        System.out.println("Value of maximum element from the collection: "+Collections.max(al));  
    }  
}  