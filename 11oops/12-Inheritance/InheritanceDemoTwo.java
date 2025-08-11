class Alpha
{
	int x;
	int y;

	void showAlpha(){
		System.out.println("Value Of x In Alpha Is :" + x);
		System.out.println("Value Of y In Alpha Is :" + y);
	}
}
class Beta extends Alpha
{
	int z;

	void showBeta(){

		System.out.println("Value Of x In Beta Is :" + x);
		System.out.println("Value of y in Beta Is :" + y);
		System.out.println("Value Of z In Beta Is :" + z);
	}

}
class InheritanceDemoTwo 
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
		Alpha a = new Alpha ();
		Beta b = new Beta ();
		b.x = 4;
		b.y = 6;
		b.z = 8;
		b.showAlpha();
		b.showBeta();
	}
}
