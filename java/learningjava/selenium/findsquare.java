package learningjava.selenium;

public class findsquare {
	
	public int findsquare(int number) {
		
		return number * number; 
	}
	
	//main method for testing

	public static void main(String[] args) {
		findsquare fn =new findsquare();
		
		int input = 5;
		int result = fn.findsquare(input);
		
		System.out.println("THE SQUARE OF"+input+"is:"+result);
		

	}

}
