package PackageAbs;

public class Child extends Parent{
	String color="blue";
	
	void display() 
	{
		//super();  this will give error we can not use this in normal method.
		System.out.println(color);
		System.out.println(super.food); //call parent class variable
		System.out.println(super.getcolor()); //call parent class method   
		super.gene();
		
	}	
	
	
	
	Child(){
		super(); //we can not use super() in normal method ,we have to use this in constructor only.	
	}
		
	Child(String name){
		super(name); //call parent class parameterized constructor
		
	}
	
}
