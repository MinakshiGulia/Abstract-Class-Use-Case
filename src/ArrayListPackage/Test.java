package ArrayListPackage;



public class Test 
{
	int a;
	
	public void display() {
		this.a=50;
	}
	Test(){
		this(10);
	}
	
	Test(int i){
		System.out.println(i);
	}
	
	public static void main(String[] args) {
		
		Test t=new Test();
		t.display();
	
}}

