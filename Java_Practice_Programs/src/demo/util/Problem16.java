package demo.util;

/*
 * Create a base class Sport with a method play(). Create subclasses Football, Basketball, and Tennis that override the play() method to print specific statements for each sport. 

   default play()    - "Playing a sport" 

   Football play()   - "Playing Football" 

   Basketball play() - "Playing Basketball" 

   Tennis play()     - "Playing Tennis" 
 */

class Sport{
	void play() {
		System.out.println("Playing a sport");
	}
}

class Football extends Sport{
	@Override
	void play() {
		System.out.println("Playing Football");
	}
}

class Basketball extends Sport{
	@Override
	void play() {
		System.out.println("Playing BasketBall");
	}
}

class Tennis extends Sport{
	@Override
	void play() {
		System.out.println("Playing Tennis");
	}
}
public class Problem16 {

	public static void main(String[] args) {
		Sport spt=new Sport();
		Sport football = new Football();
		Sport basketball=new Basketball();
		Sport tennis = new Tennis();
		
		spt.play();
		football.play();
		basketball.play();
		tennis.play();

	}

}
