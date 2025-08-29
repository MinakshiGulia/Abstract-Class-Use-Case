package PackageAbs;

public class Demo1 {

	Demo1(){
	this(1,2);
	}
	
    Demo1(int a){
    	this();
	System.out.println(a);	
	}
	
    Demo1(int a,int b){
	System.out.println(a+ " " + b);
}
public static void main(String[] args) {
	new Demo1(5);
}
	
}
