class Ram
{
	int candy;

	Ram(int candy){
		this.candy = candy;

	}
}
class Bem extends Ram
{
	int cookie;

	Bem(int candy ,int cookie ){
		super(candy);
		this.cookie = cookie ;
	}
}

class Sham extends Bem
{
	int cake;

	Sham(int candy, int cookie, int cake){
		super(candy, cookie);
		this.cake = cake;
	}
}
class SuperConstuctorDemoThree
{
	public static void main(String []args){
		Sham s = new Sham(3,4,2);
	}
}