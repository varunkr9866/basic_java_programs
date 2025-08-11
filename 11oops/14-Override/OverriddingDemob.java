class Sehwag
{
	void batting(){
		System.out.println("Hit Sixe's As Many As Possible");
	}

	void bowling(){
		System.out.println("Right Arm Half Spinner");
	}
	//no mrthod for feilding
}

class Dravid extends Sehwag
{
	void batting(){
		System.out.println("Play Like A Defence Wall");
	}
		void feilding(){
		System.out.println("Feild At Right Slip");
	}
	//no method for bowling
}

class Dhoni extends Dravid
{
	void batting(){
		System.out.println("I am A Finisher Dont Worry");
	}
		void feilding(){
		System.out.println("Feild At Long Off");
	}
	//no method for bowling
}

class OverriddingDemob 
{
	public static void main(String[] args) 
	{
		System.out.println("Welome To International Cricket");
		Dhoni d =new Dhoni();
		d.batting();
		d.feilding();
	}
	
}

