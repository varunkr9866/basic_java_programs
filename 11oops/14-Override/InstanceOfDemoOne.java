class Alpha
{
	void m1(){
		System.out.println("Inside Alpha Method 1");
	}
}

class Beta extends Alpha
{
	void m2(){
		System.out.println("Inside Beta Method 2");
	}
}
class InstanceOfDemoOne
{
	public static void main(String []args){
		Beta b = new Beta();
		Alpha a = new Alpha();
		b = (Beta)a;  //explicet Type casting
		b.m1();
		b.m2();
	}
}