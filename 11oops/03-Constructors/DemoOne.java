class Box{
	int l;
	int b;
	int h;
	
	Box(int x,int y,int z){
		l =x;
		b =y;
		h =z;
	}
	void printVolume(){
		
		int volume = l* b * h ;
		
		System.out.println("value of Box is: " + volume);
	}
	int fetchSurfaceArea(){
		
		int surfaceArea = 2 * (l * b +b * h + h * l);
		
		System.out.println("Area Return To Caller ");
		
		return surfaceArea;
	}
	void setBoxSize(int p, int q,int r){
		p =l;
		q =b;
		r =h;
	}
}
class DemoOne{
	public static void main(String []args){
		Box b = new Box(5,5,5);
		System.out.println(+b.l);
		System.out.println(+b.b);
		System.out.println(+b.h);
	}
}