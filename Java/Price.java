import java.util.Scanner;

class Price
{
	private static final double PRICE =30.5;
	
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a quantity: ");
		int quantity = sc.nextInt();
		System.out.println("The total price is: "+(quantity*PRICE));

	}
}