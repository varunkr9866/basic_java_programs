class Box
{
	private int l;
	private int b;
	private int h;

	Box(int l, int b, int h)
	{
		this.l = l;
		this.b = b;
		this.h = h;
		
	}

	void PrintValues(){
		System.out.println("Value Of l in Box Is : " + this.l);  //this keyword is mandatory cannot access the values they are private
		System.out.println("Value Of b in Box Is : " + this.b);  //this keyword is mandatory cannot access the values they are private
		System.out.println("Value Of h in Box Is : " + this.h);   //this keyword is mandatory cannot access the values they are private
	}
}
class  ThisKeywordDemoThree
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
		Box b = new Box(2,4,6);
//		System.out.println("value Of l in Box b is: " + b.l);   //We Cnanot Access Because The Instance Variabless Are Private 
		b.PrintValues();
	}
}
