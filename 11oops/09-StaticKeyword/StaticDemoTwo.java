class Alpha
{
	int p = 5;
	double q =4.534;
	static int i =2;
	static double j =3.434;

	//Instatnce Block
	void print(){
		System.out.println("Inside Instance Block ");
		System.out.println(p);
		System.out.println(q);
	}

	//Static Block
	static void show() {
		System.out.println("Inside Static Block ");
		System.out.println(i);
		System.out.println(j);
	}
}

class StaticDemoTwo{
	public static void main (String []args){
		Alpha a = null;
		a.show();//Indirect Access
		Alpha.show();//Direct Access
	}
}