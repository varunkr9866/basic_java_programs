class Test
{
	void fun(){	
	System.out.println("No Input");
	}

	void fun(int a){
		System.out.println("One Integer Input is :" +a);
	}

	void fun(int a,double b){
		System.out.println("one integer Input is " + a + "\none double integer is" +b);
	}
	void fun (double b,int a){
		System.out.println("one Double Input is " + b +   "\none Integer integer is" +a);
	}
	void fun(double b){
		System.out.println("one Double Input is " + b);
	}
}
class DemoOne{
	static public void main(String []args){
		Test t = new Test();
		t.fun();
		t.fun(20,20.4);
		t.fun(20.5556);
		t.fun(47.4667,245);
	}
}