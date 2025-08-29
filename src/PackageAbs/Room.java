package PackageAbs;

public class Room {
	
	String color;
	int rate;
	
	Room(String color,int rate){
		this.color=color;
		this.rate=rate;
	}	
	
	public static void main(String[] args) {
		Room r=new Room("orange",100);
		Room b=new Room("white",200);
		
		System.out.println("color : "+ r.color + " and " +"rate :" +r.rate);
		System.out.println("color : " + b.color +" and "+ "rate :" + b.rate);
	}
		
	}
	


