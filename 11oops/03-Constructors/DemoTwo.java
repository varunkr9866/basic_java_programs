class Triangle{
	int side_a;
	int side_b;
	int side_c;
	
	void showPerimeter(){
		int perimeter = side_a + side_b + side_c;
		System.out.println("Value Of Perimeter of triangle Is :" + perimeter);
	}
	
	Triangle(int x,int y,int z){
		side_a = x;
		side_b = y;
		side_c = z;
	}
	
	Triangle(int x){
		side_a = x;
		side_b = x;
		side_c = x;
	}
	
	Triangle(int x,int y){
		side_a =x;
		side_b =x;
		side_c =y;
	}
}
class DemoTwo{
	public static void main(String []args){
		Triangle t1 =new Triangle(5);
		t1.showPerimeter();
		
		Triangle t2 =new Triangle(12,33);
		t2.showPerimeter();
		
		Triangle t3 =new Triangle(5,4,2);
		t3.showPerimeter();
	}
}