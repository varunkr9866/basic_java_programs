class Bean {
	int x;
	int y;

	Bean (int i, int j){
		x = i;
		y = j;
	}
}
class Math {
	void add (int p, int q){
		// First Add Method
		int result ;
		result = p + q ;
		System.out.println("Value of result is " + result);
	}
	void add (Bean b){
		// First Add Method
		int result ;
		result = b.x + b.y;
		System.out.println("Value of result is " + result);
	}
}
class  Demooneb
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
		Math m = new Math();
		m.add(12,33);


	}
}
