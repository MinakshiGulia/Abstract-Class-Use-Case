package PackageAbs;

public class Cooler {
	
	void giveAir(Cooler obj) 
	{
		System.out.println("cool air");
	}
	
	void blowAir() {
		giveAir(this); //this as method argument
	}

   public static void main(String[] args) {
	Cooler c=new Cooler();
	c.blowAir();
}}
