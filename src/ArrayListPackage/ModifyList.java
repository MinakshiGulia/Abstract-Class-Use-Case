package ArrayListPackage;

import java.util.Arrays;
import java.util.List;

public class ModifyList {

	public static void main(String[] args) {
		
	
	String[] str= {"a","b","c","d"};
	List<String> p=Arrays.asList(str);
	System.out.println(p);
	
	//modify list
	p.set(1, "x");
	p.add(2, "r"); //u can not delete previous 2 index elemnt and add new one
	//p.add(4, "y");  //this will give error bcoz we converted the array into fixed size list which is 3 size 
	//now we are adding at 4 so gives error
	System.out.println(p);
}}
