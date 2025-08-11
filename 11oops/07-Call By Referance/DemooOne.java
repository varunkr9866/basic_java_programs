class Bean {
	int x;					//Instance Variable
	int y;					//Instance Variable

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
		int result = 0;
		result = b.x + b.y;
		System.out.println("Value of result is " + result);
	}
}
class DemooOne 
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
		Bean beanOne = new Bean(5,3); //created an object with b referance variable of class bean 
//		Bean beanTwo =null;
//		m.add(beeantwo);   //not possible because of null pointer exception

		Math m = new Math();
		m.add(beanOne);



	}
}
