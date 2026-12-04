import java.util.Scanner;

class ShapeCalc
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the type of shape (circle/rectangle):");
		String shape = sc.nextLine();
		double resizeFactor;
		ShapeAdapter sa;
		switch(shape) {
			case "rectangle" : System.out.println("Enter the width:");
				float width = sc.nextFloat();
				System.out.println("Enter the height:");
				float height = sc.nextFloat();
				Rectangle rect = new Rectangle(height, width);
				System.out.println("Area of the rectangle:"+rect.calculateArea());
				System.out.println("Enter the resizing factor:");
				resizeFactor = sc.nextDouble();
				sa = new ShapeAdapter(rect);
				sa.resize(resizeFactor);
				System.out.println("New area after resizing is: "+rect.calculateArea());
			break;
			case "circle" :System.out.println("Enter the radius:");
				float radius = sc.nextFloat();
				Circle circ = new Circle(radius);
				System.out.println("Area of the circle:"+circ.calculateArea());
				System.out.println("Enter the resizing factor:");
				resizeFactor = sc.nextDouble();
				sa = new ShapeAdapter(circ);
				sa.resize(resizeFactor);
				System.out.println("New area after resizing is: "+circ.calculateArea());
			break;
			default: System.out.println("Invalid shape, please try again!");
			break;
		}
	}
}