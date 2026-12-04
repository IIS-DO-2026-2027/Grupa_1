package facade;

public class TestFacade {

	public static void main(String[] args) {
		Car car = new Car();
		
		CarFacade carFacade = new CarFacade(car, 123, "key123");
		
		System.out.println(carFacade.startTheCar());

	}

}
