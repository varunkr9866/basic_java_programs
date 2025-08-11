class Sweet
{
	int Weight;

}
class Ladu extends Sweet{
		
}

class Jelabi extends Sweet
{

}

class SweetShop{

	void OrderNow(Sweet s){
		System.out.println("Order Weight Of Seet is " + s.Weight);
		System.out.println("Thanks For Ordering  ");
	}
}

class DemoOne
{
	public static void main(String[] args) 
	{
		System.out.println("Welcome To Sweet World");
		SweetShop ss = new SweetShop();
		Ladu l = new Ladu();
		l.Weight = 500;
		Jelabi j = new Jelabi();
		j.Weight = 900;
		ss.OrderNow(l);
		ss.OrderNow(j);
		

	}
}
