package demo.util;

/*
 * Create an abstract class Vehicle with abstract methods startEngine() and stopEngine(). 
 * Create subclasses Car and Motorcycle that implement these methods. 
Car 

  void  startEngine() – “Car engine started”  

  void  stopEngine() -  “Car engine stopped” 

 

MotorCycle 
   void  startEngine() – “MotorCycle engine started”  

   void  stopEngine() -  “MotorCycle engine stopped” 
 */

abstract class Vehicle{
	abstract void startEngine();
	abstract void stopEngine();
}

class Car extends Vehicle{
	@Override
	void startEngine() {
		System.out.println("Car engine started");
	}
	@Override
	void stopEngine() {
		System.out.println("Car engine stopped");
	}
}

class MotorCycle extends Vehicle{
	@Override
	void startEngine() {
		System.out.println("Motorcycle engine started");
	}
	@Override
	void stopEngine() {
		System.out.println("Motorcylce engine stopped");
	}
}

public class Problem17 {

	public static void main(String[] args) {
		Vehicle car= new Car();
		Vehicle motorcycle=new MotorCycle();
		
		car.startEngine();
		car.stopEngine();
		motorcycle.startEngine();
		motorcycle.stopEngine();

	}

}
