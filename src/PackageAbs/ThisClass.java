package PackageAbs;

public class ThisClass {

	String name;
	int roll;
	
	ThisClass(String name,int roll) {
		this.name=name;
		this.roll=roll;
		}
	
	void display() {
		System.out.println("name :" + name +" and " + "roll : " + roll);
	}
	
	
	public static void main(String[] args) {
		
		ThisClass tc=new ThisClass("Minakshi", 18);
		tc.display();
	
			
				
		}

	}


