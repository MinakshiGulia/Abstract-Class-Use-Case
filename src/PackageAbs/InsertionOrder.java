package PackageAbs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class InsertionOrder {

	public static void main(String[] args) {
		List<String> a=new ArrayList<String>();
		a.add("apple");a.add("bnana");a.add("pineapple");a.add("guava");a.add("apple");
		System.out.println(a);
		System.out.println("the fruit is : " + a.get(3));
		
		System.out.println("............Add element using Arrays class........................");
		List<String> ab=Arrays.asList("bottle","spoon","kettle");
		System.out.println(ab);
		
		System.out.println("...........duplicate not allowed in set.........................");
		Set<String>b=new LinkedHashSet<String>();
		b.add("water");
		b.add("food");
		b.add("water"); //not add water again
		System.out.println(b);
		
		System.out.println(".........................sorting the list...................");
		List<Integer> c= Arrays.asList(7,2,6,1,8);
		Collections.sort(c);
		System.out.println(c);
		
		System.out.println("........................backward iterate...................");
		List<String> items=Arrays.asList("pillow","blanket","almirah");
		System.out.println("backward print element");
		ListIterator<String> itr=items.listIterator(items.size());
		while(itr.hasPrevious()) {
			System.out.println(itr.previous()); 
			
	    System.out.println("..............Remove duplicate from list using set...........");	
	    List<String> alphabet=Arrays.asList("a","b","a","d","b","f");
	    Set<String> noDuplicate= new HashSet<String>(alphabet);
	    System.out.println(noDuplicate);
	    
	    System.out.println("............insertion order maintain in set..........");	
	    Set<String> ins=new LinkedHashSet<>();
	    ins.add("a"); ins.add("f"); ins.add("c"); ins.add("k"); ins.add("w");
	    System.out.println(ins);
	    System.out.println("............sort the set..........");
	    Set<String> sortt=new TreeSet<>(ins);
	    System.out.println(sortt);
	    
	    System.out.println("............Map..........");
	    Map<String, String> ma=new HashMap<String,String>();
	    ma.put("In", "India");ma.put("UK", "United");ma.put("US", "State");
	    System.out.println(ma);
	    
	    
	}}}
		