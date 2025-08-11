class ShekarDhawan
{
	void batting(){
		System.out.println("Hit Sixe's As Many As Possible");
	}

	void feilding(){
		System.out.println("Feild At Stright");
	}
	//no mrthod for feilding
}

class YuvaRaj extends ShekarDhawan
{
	void batting(){
		System.out.println("I Will Hit 6 Sixex");
	}

		void bowling(){
		System.out.println("Left Arm Half Spinner");
	}

		void feilding(){
		System.out.println("Feild At Right Slip");
	}
	
}

class zaheerKhan extends YuvaRaj
{
	void battiting(){
		System.out.println("I don't know");
	}
		void feilding(){
		System.out.println("Feild At Long Off");
	}
	//no method for bowling
}

class DemoTwo{
	public static void main(String []args){
		ShekarDhawan sk = new ShekarDhawan();
		sk.batting();
		sk.feilding();

		zaheerKhan zk = new zaheerKhan();   //Every Method Is OverRidden
		zk.batting();
		zk.bowling();
		zk.feilding();
		}
}
