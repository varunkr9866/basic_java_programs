class A
{
	void m1()
	{
		final int i=8 ;
	//	i ++;
		System.out.println("Val of i is " + i);
/*		int a = 5;
		int b = 8;
		i = a+b;
		i =3;*/
		System.out.println("Val of i is " + i);
	}

	void m2(final int p)
	{
		System.out.println("Val of p is " + p);
		int total;
		int a = 5;
		int b = 8;
		total = a+ b;
		System.out.println("Val of total is " + total);
		
	}
}

class FinalLocalVariableDemo 
{
	public static void main(String[] args) 
	{
//		System.out.println("Hello World!");
		A a = new A();
//		m1.i =23;     //cannot do it 
		a.m2(5);
		a.m2(7);
//		a.m2

	}
}