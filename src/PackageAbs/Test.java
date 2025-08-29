package PackageAbs;

public class Test {
	
	void setDisplay(Test t) {
		System.out.println("passing argument");
	}
	
	void getDisplay() {
		setDisplay(this);
	}

	public static void main(String[] args) {
	Test h=new Test();
	h.getDisplay();

	}

}
