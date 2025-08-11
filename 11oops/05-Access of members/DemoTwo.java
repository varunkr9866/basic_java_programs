class BeanBag
{
	private int Weight;				//Instance Variable(private)
	private String Colour;

	BeanBag(int w,String c){
		Weight = w;
		Colour = c;
	}
}
class DemoTwo 
{
	public static void main(String[] args) 
	{
		//System.out.println("Hello World!");
		BeanBag b1 = new BeanBag(5,"Red");
		BeanBag b2 = new BeanBag(3, "Blue");
//		b1.Colour ="pink";      //not possible to invoke as the String Variable Is Private
//		b1.Weight = 5;			 //not possible to invoke as the primitive Varable Is Private
	}
}
