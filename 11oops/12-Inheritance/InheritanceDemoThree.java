class Ramu
{
	int x = 345;
	int y = 375;
	int z = 234;

	void showRamu(){
		System.out.println("Value of x in Ramu is :" + x);
		System.out.println("Value of y in Ramu is :" + y);
		System.out.println("Value of z in Ramu is :" + z);

	}
}

class Shamu extends Ramu
{
	int p = 534;
	int q = 756;
	int r = 352;

	void showShamu(){
		System.out.println("Value of p in Shamu is :" + p);
		System.out.println("Value of q in Shamu is :" + q);
		System.out.println("Value of r in Shamu is :" + r);
		System.out.println("Value of x in Shamu is :" + x);
		System.out.println("Value of y in Shamu is :" + y);
		System.out.println("Value of z in Shamu is :" + z);
		
	}
}
class InheritanceDemoThree 
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
		Shamu s = new Shamu();
		s.showShamu();
	}
}
