package PackageAbs;

public class ThisKeywordInvokeMethod {
	
	public void setdisplay() {
		System.out.println("my");
	}
	
	public void getdisplay() {
		this.setdisplay();
		System.out.println("gurupapa");
	}

	public static void main(String[] args) {
		
		ThisKeywordInvokeMethod tv=new ThisKeywordInvokeMethod();
		tv.getdisplay();

	}

}
