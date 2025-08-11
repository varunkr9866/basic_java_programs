class Triangle{
	int side_a;
	int side_b;
	int side_c;
	{
		System.out.println("Inside The Instance Block :");
	}
	void showPerimeter(){
		int perimeter = side_a + side_b + side_c;
		System.out.println("Value Of Perimeter of triangle Is :" + perimeter);
	}
	
	Triangle(int x,int y,int z){

		System.out.println("Inside The Triangle Constructor Block :");
		side_a = x;
		side_b = y;
		side_c = z;
	}
	
	Triangle(int x){
				System.out.println("Inside The Triangle Constructor Block :");
		side_a = x;
		side_b = x;
		side_c = x;
	}
	
	Triangle(int x,int y){
				System.out.println("Inside The Triangle Constructor Block :");
		side_a =x;
		side_b =x;
		side_c =y;
	}
}
class Bean {
	int x;
	int y;

	{
		System.out.println("Inside Instance Block Of class Bean"  );
	}

	Bean (int i, int j){

				System.out.println("Inside The Bean Constructor Block :");
		x = i;
		y = j;
	}
}
class InstanceDemo{
	public static void main(String []args){

		Triangle t1 = new Triangle(12,13,43);
//		Bean b1 = new Bean(4,5);

		t1.showPerimeter();

		Triangle t2 = new Triangle(1,13,43);
//		Bean b2 = new Bean(4,6);
		t2.showPerimeter();


/*		Triangle t3 = new Triangle(12,1,43);
		Bean b3 = new Bean(4,9);


		Triangle t4 = new Triangle(12,13,4);
		Bean b4 = new Bean(3,5);*/
	}
}