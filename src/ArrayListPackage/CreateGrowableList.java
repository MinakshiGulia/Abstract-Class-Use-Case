package ArrayListPackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CreateGrowableList {

	public static void main(String[] args) {
		String[] str= {"a","b","c","d"};
		
		//1. this list is fixed in size, u can't add or remove elements. can only update element by set method
		//List<String> p=Arrays.asList(str);
		//p.add("e") this will give error
		
		//2. u can make dynamic list in which you can add remove element
		List<String> p= new ArrayList<>(Arrays.asList(str));
        System.out.println(p);
        p.add("e");
        p.addFirst("k");
        p.addLast("s");
        p.remove(5);
        System.out.println(p);
	}

}
