package learningjava.selenium;

public class student {

	 //instance variable
static String name;
int age;
int rollnumber;


//constructor to intization  variable

public student (String name,int age, int rollnumber) {
	
	this.name=name;
	this.age =age;
	this.rollnumber=rollnumber;
	
}

// method to display student details

public void isplaydetails() {
	System.out.println("student deatisl");
	System.out.println("name shalini");
	System.out.println("age 28");
	System.out.println("rollnumber 5");
		
	
}

// main method for testing
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		student sn=new student(name, 28, 5);
		
		System.out.println("rollnumber 5");
		System.out.println("name shalini");
		System.out.println("age 28");
		

	}
}
