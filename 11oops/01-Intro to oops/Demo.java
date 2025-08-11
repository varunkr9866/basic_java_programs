class Box{
	int l = 5;
	int b = 5;
	int h = 5;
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
class Demo{
	public static void main(String []args){
	Box b = new Box(); 
	}
}