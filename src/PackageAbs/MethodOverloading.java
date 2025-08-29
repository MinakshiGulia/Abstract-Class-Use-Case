package PackageAbs;

public class MethodOverloading {
	
	int add(int x, int y) {
		return x+y;
	}
	
	int add(int x,int y,int z) {
		return x+y+z;
	}
	
	double add(double x, double y) {
		return x+y;
	}

	public static void main(String[] args) {
		
		MethodOverloading m=new MethodOverloading();
		System.out.println(m.add(2, 3));
		System.out.println(m.add(2, 3,5));
		System.out.println(m.add(4.5, 8.9));

	}

}
