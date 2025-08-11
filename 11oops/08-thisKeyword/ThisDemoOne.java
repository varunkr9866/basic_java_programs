class Box 
{
	int l;
	int b;
	int h;

	void  printvolume(){
		int Volume ;
		Volume = l* b* h;
		System.out.println("value of volume in box is :" + Volume);
	}
	void fetchSurfaceArea(){
		int SurfaceArea;
		SurfaceArea = 2 *(l * b + b * h +h * l );
		System.out.println("value of SurfaceArea in box is :" + SurfaceArea);
		}

		void setBoxSize(int x, int y,int z){
			l = x;
			b = y;
			h = z;

		}

		Box(int x, int y,int z){
		l = x;
		b = y;
		h = z;
		System.out.println("Inside Fist Constructor");
		}

		Box (){
			System.out.println("Inside Default Constructor");
			
		}

	{
		System.out.println("Adress Of Current Running Box Object Is :" + this );
		
	}

}
class ThisDemoOne 
{
	public static void main(String[] args) 
	{
		Box box  = new Box();
		Box box1 = new Box(2,4,6);
		
	}
}
