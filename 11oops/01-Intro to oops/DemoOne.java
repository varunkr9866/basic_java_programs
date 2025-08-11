class Box{
	int l = 5;
	int b = 5;
	int h = 5;
	void printVolume(){
		
		int volume = l * b * h ;
		System.out.println("value of Box is: " + volume);
	}
	int fetchSurfaceArea(){
		
		int surfaceArea = 2 * (l * b +b * h + h * l);
		System.out.println("Area Return To Caller ");
		
		return surfaceArea;
	}
}
class DemoOne{
	public static void main(String []args){
		Box b1 = new Box();
		System.out.println("Inside Box b1 Values Are :");
		b1.printVolume();
		int s1 = b1.fetchSurfaceArea();
		System.out.println("value of surface area of b1 is :" +s1);
		
		Box b2 = new Box();
		System.out.println(" Inside Box b2 Values Are :");
		System.out.println(" Box b2 Value of l is :" +b2.l);
		System.out.println(" Box b2 Value of b is :" +b2.b);
		System.out.println(" Box b2 Value of h is :" +b2.h);
		b2.l = 10;
		b2.b = 20;
		b2.h = 30;
		System.out.println(" Box b2 Changed Value of l is :" +b2.l);
		System.out.println(" Box b2 Changed Value of b is :" +b2.b);
		System.out.println(" Box b2 Changed Value of h is :" +b2.h);
		
		Box b3 = new Box();
		System.out.println("Inside the box b3 :");
		b3.printVolume();
		b3.l = 25;
		b3.b = 35;
		b3.h = 45;
		b3.printVolume();
		int s3 = b3.fetchSurfaceArea();
		System.out.println("value of surface area of b3 is :" + s3);
	}
}