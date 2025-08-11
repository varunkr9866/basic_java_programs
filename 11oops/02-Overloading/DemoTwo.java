class Math{
	
	void add(){
		System.out.println("No Input");
	}

	void add(int a,int b){
		System.out.println("Sum of Two Numbers is :" +(a +b));
	}
	void add(double a,double b){
		System.out.println("Sum of Two Double Numbers is :" +(a +b));
	}
	void add (long a,long b){
		System.out.println("Sum of Two Long Numbers is :" +(a +b));
	}
}
class DemoTwo{
	public static void main(String []args){
		Math m = new Math();
		m.add();
		m.add(2,5);
		m.add(22.5,4546.656);
		m.add(27483489L,8347463435L);
	}
}