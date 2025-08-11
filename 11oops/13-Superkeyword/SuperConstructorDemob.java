class Box
{
	int l ;
	int b ;
	int h ;

	Box (int l, int b ,int h){
		this.l = l;
		this.b = b;
		this.h = h;
	}
	Box (){
		
		
	}

	void showBox(){
		System.out.println("Value Of l in Box is :" +l);
		System.out.println("Value Of b in Box is :" +b);
		System.out.println("Value Of h in Box is :" +h);
	}

}

class Courier extends Box
{
	String City ;
 
	Courier (int l, int b,int h, String City){
		super(l,b,h);
		this.City = City;
	}
}
class SuperConstructorDemob
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
		Courier c = new Courier(2,4,6,"Agra");
		
		
	}
}
