class Triangle{
	int side_a;							//No.1 Member Of The Class  (Instance Variable)
	int side_b;							//No.2 Member Of The Class  (Instance Variable)
	int side_c;							//No.3 Member Of The Class  (Instance Variable)
	
	void showPerimeter(){				//No.4 Member Of The Class   (Instance Method-1)

		int perimeter = side_a + side_b + side_c;  //permiter is a local veriable
		System.out.println("Value Of Perimeter of triangle Is :" + perimeter);
	}

	void ninPinda(){					//No.5 Member Of The Class   (Instance Method-2)

		System.out.println("Print Inin Pinda");
		showPerimeter();
	}
	
	Triangle(int x,int y,int z){         //No.6 Member Of The Class   (Overload Constructor -1)

		ninPinda();
		showPerimeter();
		side_a = x;
		side_b = y;
		side_c = z;
	}
	
	Triangle(int x){					//No.7 Member Of The Class   (Overload Constructor -2)

		ninPinda();
		showPerimeter();;
		side_a = x;
		side_b = x;
		side_c = x;
	}
	
	Triangle(int x,int y){             //No.8 Member Of The Class     (Overload Constructor -3)

		ninPinda();
		showPerimeter();
		side_a =x;
		side_b =x;
		side_c =y;
	}
}
class DemoOne{
	public static void main(String []args){
		Triangle t1 =new Triangle(5);
		t1.showPerimeter();
		
		Triangle t2 =new Triangle(12,33);
		t2.showPerimeter();
		
		Triangle t3 =new Triangle(5,4,2);
		t3.showPerimeter();
	}
}