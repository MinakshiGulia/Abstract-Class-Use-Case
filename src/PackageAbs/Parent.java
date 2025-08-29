package PackageAbs;

public class Parent {

	String food="cake";
	private String color="Red";
	
	Parent(){
		System.out.println("Parent constructor");
	}
	
	Parent(String name){
		System.out.println("Parent name :" + name);
	}
	
     public void gene() {
     System.out.println("parent gene");
     } 
    
     public String getcolor() {
    	 return color;
     }




}

