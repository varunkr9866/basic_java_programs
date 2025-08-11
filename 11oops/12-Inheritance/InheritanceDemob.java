class A
{
	int i;
	int j;

	void print (){
		System.out.println("Value Of i Is :" + i);
		System.out.println("Value Of i Is :" + j);
	}
}

class B extends A
{
	int x;
	int y;
	
	void show (){
		System.out.println("Value Of i Is :" + x);
		System.out.println("Value Of i Is :" + y);
	}
}
class InheritanceDemob 
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");

		B b = new B();
		b.x = 3;
		b.y = 6;

		b.i = 8;
		b.j = 7;
		b.print();
		b.show();
	}
}
