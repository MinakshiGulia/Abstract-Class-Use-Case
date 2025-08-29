package ArrayListPackage;

import java.util.Arrays;
import java.util.List;

public class PrintArrayVslist {

	
		public static void main(String[] args) {
			
			
			String[] str= {"aaa","bbb","ccc"};
			 
			for(String n:str) {
				System.out.print( n + " "); //to print array u need loop
			}
			
			List j=Arrays.asList(str);
			System.out.println(j); //list can print by this , u dont need loop
			
			
		}}


