package PackageAbs;

abstract class Car 
{
	
	abstract int price();
	abstract String color();
	
	public void start() 
	{
		System.out.println("abc");
	}
}
  class Gaadi extends Car 
  {
	
	  int price() {
	  return 10;}
	  
	  String color() {
	  return "Red";}
  }  
	  
  