class Junior
{
	int  x;
	Junior(int x){
		this.x = x;
	}
}

class SubJunior extends Junior
{
	int y;

	SubJunior(int x, int y){
		super(x);
		this.y = y;
		}

}

class Senior extends SubJunior
{
	int z;

	Senior(int x, int y,int z){
		super(x,y);
		this.z = z;
	}
}
class ConstructorDemoThree 
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
		Senior s = new Senior(2,4,6);
		System.out.println("Value of x is :" +s.x);
		System.out.println("Value of y is :" +s.y);
		System.out.println("Value of z is :" +s.z);
	}
}
