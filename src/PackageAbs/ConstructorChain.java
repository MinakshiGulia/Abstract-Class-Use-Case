package PackageAbs;

public class ConstructorChain 
{
	ConstructorChain()
	{
		System.out.println("parent");
	}
}

class SubConChain extends ConstructorChain{
	SubConChain()
	{
		//super();
		System.out.println("child");
	}
}

class abc extends ConstructorChain{
	abc()
	{
		super();
		System.out.println("abc");
	}
}

