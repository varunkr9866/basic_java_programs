class Ramu
{
	int x = 584;
	int y = 432;
	int z = 243;

	void showRamu(){
		System.out.println("Value Of x in Ramu is :" +this.x);
		System.out.println("Value Of y in Ramu is :" +this.y);
		System.out.println("Value Of z in Ramu is :" +this.z);
	}

}

class Bemmu extends Ramu
{
	int x = 54;
	int y = 43;
	int z = 34;
 
	void showBemmu(){
		System.out.println("Value Of x in Bemmu is :" + this.x);
		System.out.println("Value Of y in Bemmu is :" + this.y);
		System.out.println("Value Of z in Bemmu is :" + this.z);
		System.out.println("Value Of x in Ramu is :" + super.x);
		System.out.println("Value Of y in Ramu is :" + super.y);
		System.out.println("Value Of z in Ramu is :" + super.z);
	}
}

class Manu extends Bemmu
{
	int x = 453;
	int y = 344;
	int z = 347;

	void showManu(){
		System.out.println("Value Of x in Manu is :" + this.x);
		System.out.println("Value Of y in Manu is :" + this.y);
		System.out.println("Value Of z in Manu is :" + this.z);
		System.out.println("Value Of x in Bemmu is :" + super.x);
		System.out.println("Value Of y in Bemmu is :" + super.y);
		System.out.println("Value Of z in Bemmu is :" + super.z);
	}
}
class SuperKeywordDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
		Bemmu b = new Bemmu();
		Manu m = new Manu();
		b.showBemmu();
		m.showManu();
		
	}
}
