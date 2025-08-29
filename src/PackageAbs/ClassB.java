package PackageAbs;

public class ClassB{

	ClassB(){
		
		ClassA a=new ClassA(this);
	}
	
	public static void main(String[] args) {
		ClassB cb=new ClassB();
		
	}
}
