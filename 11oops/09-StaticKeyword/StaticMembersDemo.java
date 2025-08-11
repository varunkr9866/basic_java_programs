class Alpha
{
	int p;
	double q;
	static int i;
	static double j;

	{
		System.out.println("Inside Instance Block ");
		System.out.println(p);
		System.out.println(q);
	}

	static {
		System.out.println("Inside Static Block ");
		System.out.println(i);
		System.out.println(j);

	}
	
}
class StaticMembersDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
		Alpha a ;
		a = new Alpha();
		System.out.println(+ a.i);
		System.out.println(+ a.j);
	}
}
