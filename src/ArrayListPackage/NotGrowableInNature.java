package ArrayListPackage;

import java.util.Arrays;
import java.util.List;

public class NotGrowableInNature {

	public static void main(String[] args) {
		
	//1 arrays are fixed in size change 3to 7etc otherwise give error
	String[] str= new String[3];
	str[0]="a";
	str[1]="b";
	str[2]="c";
	str[3]="d";
	str[4]="f";
	
	System.out.println(Arrays.toString(str));
	
for(String m: str) {
 	System.out.print(m +" ");
}


//2 this list is fix in size
List<String> p=Arrays.asList(str);
	
}}
