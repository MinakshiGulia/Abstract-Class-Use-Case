package PackageAbs;

public interface Shape 
{
	void show1();
	
}

class Circle implements Shape{
	 
	public void show1() {
		System.out.println("circle draw");
	}
}

class Oval implements Shape{
	
	public void show1() {
		System.out.println("oval draw");
	}
}

class polyinterface{
	public static void main(String args[]) {
	Shape s;
	
	s=new Circle();
    s=new Oval();
}}
