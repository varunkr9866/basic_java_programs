class LableLoopDemo{
	public static void main(String []args){
		System.out.println("Start Of Nested Looop");
		Outer :for (int i = 0;i< 5 ;i ++ )
		{
			System.out.println("Inside The Inner Loop");
			Inner :for (int j = 3;j > 0 ;j -- )
			{
				System.out.println("Outside The Loop");
			}
		}
	}
}