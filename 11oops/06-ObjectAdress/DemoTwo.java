class Box
{
	private int w;
	private int h;
	private int d;

	Box(int x,int y, int z)
	{
		w = x;
		h = y;
		d = z;
	}

	int volume()
	{
		int l = 0;
		l = w * h * d;
		return l;
	}
}

class Test
{
	private int x ;

	Test(int a)
	{
		x = a;
	}

	void fun()
	{
		System.out.println("Value of x in is " + x);
	}
	
	private void m1()
	{
		System.out.println("inside m1");
	}

	void m2()
	{
		m1();
		System.out.println("inside m2");
	}

}

class DemoTwo{
	public static void main(String []args){
			Box b1 = new Box(3,4,5);
			Test t1 = new Test(5);
			Test t2 = new Test(7);
			Box b2 = new Box(3,7,5);
			System.out.println("Adress Before Of b1 is :" + b1);

			int v =b1.volume();
			System.out.println("Value of Volume of b1 is :" + v );
			System.out.println("Adress Before Of b2 is :" + b2 );

			System.out.println("Adress Before Of t1 is :" + t1 );
			System.out.println("Adress Before Of t2 is :" + t2 );

			b2 = b1;      //Both Of Them Now Refers To Same Object That Is b1
			System.out.println("Adress After Of b1 is :" + b1 );
			System.out.println("Adress After Of b2 is :" + b2 );

			t2 = t1;     //Both Of Them Now Refers To Same Object That Is t1
			System.out.println("Adress After Of t1 is :" + t1 );
			System.out.println("Adress After Of t2 is :" + t2 );

//			b2 = t1   //not possible because different class objects

	}
}