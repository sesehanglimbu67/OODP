package week1;

class Book {
	private String title;
	private String author;
	private int year;

	public Book(String title, String author, int year) {
		this.title = title;
		this.author = author;
		this.year = year;
	}

	@Override
	public String toString() {
		return "\"" + title + "\" by " + author + " (" + year + ")";
	}
}

public class qns11 {

	public static void main(String[] args) {
		Book book = new Book("Effective Java", "Joshua Bloch", 2018);
		System.out.println(book);
	}

}