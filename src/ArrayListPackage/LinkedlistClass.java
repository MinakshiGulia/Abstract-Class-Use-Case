package ArrayListPackage;

import java.util.LinkedList;

public class LinkedlistClass {
	public static void main(String[] args) {
	
	LinkedList<Integer> list = new LinkedList<>();
    list.addFirst(10);
    list.addLast(20);
    list.add(30);
    list.offerLast(80);
    if(list.contains(100)) {
    	System.out.println("yes");
    }
    else {
    	System.out.println("no");
    }
   
    list.offerFirst(50);
    System.out.println(list);
    System.out.println(list.getFirst());
    System.out.println(list.getLast());
    System.out.println(list.size());
    System.out.println(list.hashCode());
    System.out.println(list.indexOf(30));
    System.out.println(list.isEmpty());
    System.out.println(list.offer(20));

    
  
}
}