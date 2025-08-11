class LoopDemoFour{
	public static void main(String []args){
		int []z = {34,37,23,21};
		int sum = 0;
		for(int a : z)
		{
			sum = a + sum;
		}
		System.out.println("value Of Sum Of []z is :" + sum);
	}
}