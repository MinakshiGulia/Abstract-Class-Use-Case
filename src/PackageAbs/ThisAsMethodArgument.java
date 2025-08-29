package PackageAbs;

public class ThisAsMethodArgument {

	void print(ThisAsMethodArgument obj) {
        System.out.println("Method called with this reference");
    }

    void display() {
        print(this); // Passing current object
    }

    public static void main(String[] args) {
    	ThisAsMethodArgument t = new ThisAsMethodArgument();
        t.display();
    }
}

