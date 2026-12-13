package week1;

class Rectangle {
	private double width;
	private double height;

	public Rectangle(double width, double height) {
		this.width = width;
		this.height = height;
	}

	@Override
	public String toString() {
		return "Rectangle [Width: " + width + ", Height: " + height + "]";
	}
}

public class qns12 {

	public static void main(String[] args) {
		Rectangle rect = new Rectangle(10.5, 5.0);
		System.out.println(rect);
	}

}