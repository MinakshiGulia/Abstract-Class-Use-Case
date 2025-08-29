package PackageAbs;

public class Dog extends SuperKeyword{
	Dog()
	{
	super();
	System.out.println("child bark");
	}

	
	void sound() {
	System.out.println("child sound");}
	
    void callParentSound() {
    super.sound();
    
     }}
