class Alpha
{
	int i = 24;

	void printAlpha(){
		System.out.println("Inside The Alpha Class  ");
		System.out.println("Value of i Is:" + i);
	}
}
class Beta extends Alpha
{
	double d = 3.433;

	void printBeta(){
		super.printAlpha();
		System.out.println("Inside The Beta Class  ");
		System.out.println("Value of d Is:" + d);
	}
}
class SuperMethodsDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
		Beta b = new Beta();
		b.printBeta();
	}
}
