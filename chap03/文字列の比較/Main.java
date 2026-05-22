public class Main {
	public static void main(String[] args) {
			System.out.print("入力>");
			String str = new java.util.Scanner(System.in).nextLine();
			if (str.equals ("dog")) {
				System.out.println("同じ");
			} else {
				System.out.println("違う");
		}
	}
}