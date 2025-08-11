class Box{
	int l ;
	int b ;
	int h ;
	void printVolume(){
		
		int volume = l* b * h ;
		
		System.out.println("value of Box is: " + volume);
	}
	int fetchSurfaceArea(){
		
		int surfaceArea = 2 * (l * b +b * h + h * l);
		
		System.out.println("Area Return To Caller ");
		
		return surfaceArea;
	}
}
class DemoThree{
	public static void main(String []args){
		Box b1 = new Box();
		b1.l = 5;
		b1.b = 5;
		b1.h = 5;
		System.out.println("Adress Of Box B1 is :" +b1);
        b1.printVolume();
		int s1 = b1.fetchSurfaceArea();
		System.out.println("Surface Area Of b1 Box Is :" +s1);

		Box b2 = new Box();
		b2.l = 10;
		b2.b = 20;
		b2.h = 30;
		System.out.println("Adress Of Box b2 is :" +b2);
		b1.printVolume();
		int s2 = b2.fetchSurfaceArea();
		System.out.println("Surface Area Of b2 Box Is :" +s2);

		Box b3 = new Box();
		b2.l = 25;
		b2.b = 35;
		b2.h = 45;
		System.out.println("Adress Of Box b2 is :" +b3);
		b3.printVolume();
		int s3 = b3.fetchSurfaceArea();
		System.out.println("Surface Area Of b2 Box Is :" +s3);

	}
}