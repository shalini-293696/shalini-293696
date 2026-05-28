package learningjava.selenium;

public class car {

	 //instance variable
	static String brand;
	static int model;
	int price;


	//constructor to intization  variable

	public car (String brand,int model, int price) {
		
		this.brand=brand;
		this.model =model;
		this.price=price;
	// methods
		
		//public  void car() {
			
			System.out.println(brand+""+model+"hasstartedvroom");
			}
        public void stopcar() {
			
			System.out.println(brand+""+model+"hasstopedsafely");
			}
	

	// main method for testing
		public static void main(String[] args) {
		
			
			// TODO Auto-generated method stub
			car cn=new car("suzuki",2023, 5);
		
			
			//System.out.println("rollnumber 5");
			
			//System.out.println("name shalini");
			//System.out.println("age 28");
			
			//testing methods
			
			//mycar.startar();
			//mycar.stopcar();
			
			

		}

}
