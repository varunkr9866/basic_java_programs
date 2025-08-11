class Animal
{
	
}

class Dog extends Animal
{
	
}

class Laborator extends Dog
{

}

class InstanceDemoThree 
{
	public static void main(String[] args) 
	{
		System.out.println("Welcome To The World Of Coding ");
		Animal a = new Animal();
		Dog d = new Dog();
		Laborator l = new Laborator();


		System.out.println("Is 'l' Instance Of Animal " +(l instanceof Animal));
		System.out.println("Is 'd' Instance Of Animal " +(d instanceof Animal));
		System.out.println("Is 'a' Instance Of Animal " +(a instanceof Animal));


		System.out.println("Is 'l' Instance Of Dog " +(l instanceof Dog));
		System.out.println("Is 'd' Instance Of Dog " +(d instanceof Dog));
		System.out.println("Is 'a' Instance Of Dog " +(a instanceof Dog));


		System.out.println("Is 'l' Instance Of Laborator " +(l instanceof Laborator));
		System.out.println("Is 'd' Instance Of Laborator " +(d instanceof Laborator));
		System.out.println("Is 'a' Instance Of Laborator " +(a instanceof Laborator));
	}
}
