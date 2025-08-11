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

		void setBoxSize (int x, int y, int z){
			l = x;
			b = y;
			h = z;
		}
}
class DemoFour{
	public static void main(String []args){
		Box b1 = new Box();
		Box b2 = new Box();
		Box b3 = new Box();
		b1.setBoxSize(5, 5, 5);
		b2.setBoxSize(10, 20, 30);
		b3.setBoxSize(25, 35, 45);

		System.out.println("SurfaceArea of Box b1 is :" +b1.fetchSurfaceArea());
		b1.printVolume();
		System.out.println("SurfaceArea of Box b2 is :" +b2.fetchSurfaceArea());
		b2.printVolume();
		System.out.println("SurfaceArea of Box b3 is :" +b3.fetchSurfaceArea());
		b3.printVolume();
	}
}