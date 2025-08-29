package PackageAbs;



class Main {
    public static void main(String[] args) {
        Car myCar = new Gaadi(); // abstraction in action
        myCar.price();
        myCar.color();
        
        ClassOverride c=new ClassOverride();
        c.show();
        
        sub b=new sub();
        b.show();
        
        ClassOverride d=new sub();
        d.show();
        
        ConstructorChain cc=new ConstructorChain();
    	SubConChain sc=new SubConChain();
    	abc aa=new abc();
        
        Person p=new Person();
        p.setName("minu");
        p.setAge(30);
        System.out.println( p.getName());
        System.out.println( p.getAge());
       
        BankAccount ba=new BankAccount();
       
        ba.setDeposit(1000);
        ba.setWithdraw(500);
       
        System.out.println(ba.getBalance());
        
        SuperKeyword sk=new SuperKeyword();
        sk.sound();
        
        Dog db=new Dog();
        db.callParentSound();
        db.sound();
      
        Child cd=new Child();
        cd.display();
        Child m=new Child("Kiran");
        
        
        
        
}}

	



