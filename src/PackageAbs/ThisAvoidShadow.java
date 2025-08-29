package PackageAbs;

public class ThisAvoidShadow {
String name;

	
		ThisAvoidShadow(String name) {
			this.name=name;
		}
		
		
		void display() {
			System.out.println(name);
		}
		public static void main(String[] args) {
			//ThisAvoidShadow ta=new ThisAvoidShadow("minakshi");	
			//ta.display();
			
			new ThisAvoidShadow("min").display();
	}

}
