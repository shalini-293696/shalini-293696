package learningjava.selenium;

public class palindrome {
	
	
	public static void main(String[] args) {
		
		palindrome pn=new palindrome();
		
		System.out.println("is 121 a palindrome?"+ pn.ispalindrome(121));
		System.out.println("is 122 a palindrome?"+ pn.ispalindrome(122));
		System.out.println("is 123 a palindrome?"+ pn.ispalindrome(123));
		System.out.println("is 124 a palindrome?"+ pn.ispalindrome(124));

		
	}


	
	public boolean ispalindrome(int number) {
		//step1 convert the number to text
		
		String original=Integer.toString(number);
		
		//step2 Reverse the text
		
		String reversed=new StringBuilder(original).reverse().toString();
		
		//step3 compare them
		
		return original.equals(reversed);
	}
}
