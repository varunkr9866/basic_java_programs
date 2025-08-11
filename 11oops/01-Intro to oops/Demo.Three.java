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
		Box b = new Box;
		int b.l = 5;
		int b.2 = 5;
		int b.3 = 5;

	}
}