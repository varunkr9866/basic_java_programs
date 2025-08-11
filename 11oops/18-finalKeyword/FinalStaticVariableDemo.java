class A
{
	final static int i  ; // 1 hardcoding

	static // 2 static block
	{
		i = 10;
	} 
/*	A(int x)   //in Method We Cannot
	{
		i = x;
	}*/

	
};

class FinalStaticVariableDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
		System.out.println("Value of i is " +A.i);
		
	}
}