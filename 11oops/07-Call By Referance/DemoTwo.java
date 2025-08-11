class Bean
{
	int x;
	int y;

	Bean(int i, int j){
		x = i;
		y = j;
	}
}
class ResultBean
{
	int sum;
	int difference;
	int product;
	int quotient;
	int reminder;
}
class Math
{
	ResultBean allArthmetic(Bean bean){
		ResultBean rs = new ResultBean();
		rs.sum = bean.x + bean.y;
		rs.difference = bean.x - bean.y;
		rs.product = bean.x * bean.y;
		rs.quotient = bean.x / bean.y;
		rs.reminder = bean.x % bean.y;
		return rs;
	}
		
}
class DemoTwo 
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
		Bean b = new Bean(6,3);
		Math m = new Math();
		ResultBean result = m.allArthmetic (b);
		System.out.println("Value Of sum is " + result.sum);
		System.out.println("Value Of difference is " + result.difference);
		System.out.println("Value Of product is " + result.product);
		System.out.println("Value Of reminder is " + result.reminder);
	}
}
