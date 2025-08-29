package PackageAbs;

public class ThisKeywordInvokeCurrentClassConstructor {
	
	String name;
	int age;
	
	ThisKeywordInvokeCurrentClassConstructor(){
	this("pooja",55); //call parameterized constructor
	
	}
	
	ThisKeywordInvokeCurrentClassConstructor(String name,int age){
		this.name=name;
		this.age=age;
	}
	
	public void display() {
		System.out.println(name + age);
	}
	
	public static void main(String[] args) {
		ThisKeywordInvokeCurrentClassConstructor aa=new ThisKeywordInvokeCurrentClassConstructor();
		aa.display();
	
		
	}
	}
	
	

