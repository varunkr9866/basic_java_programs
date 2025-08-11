class Box
{
	int l;
	int b;
	int h;
	
	void setBoxSize(int l, int b, int h){
		this.l = l;
		this.b = b;
		this.h = h;
	}

	void printValues(){
		System.out.println("value Of l is:" + l);
		System.out.println("value Of b is:" + b);
		System.out.println("value Of h is:" + h);
	}
}
class  thiskeywordDemoTwo
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
		Box b = new Box();
		b.printValues();   //Before The Values Of Instance Variables Are
		b.setBoxSize(2,4,5);
		b.printValues();//After The Values Of Instance Variables Are
	}
}
