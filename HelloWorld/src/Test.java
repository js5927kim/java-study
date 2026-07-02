
public class Test {

	public static void main(String[] args) {

		for (int i = 1; i <= 50; i++) {

			int num1 = i / 10;
			int num2 = i % 3;

			if (num1 < 1 && num2 == 0) {
				System.out.println("짝");
			} else if (num1 > 1 && num1 < 2 && (i-10)%3 == 0) {
				System.out.println("짝");
			} else if (num1 > 2 && num1 < 3 && (i-20)%3 == 0) {
				System.out.println("짝");
			}else if (num1 > 3 && num1 < 4 ) {
				System.out.println("짝짝");
			} else if (num1 > 4 && (i-40)%3 == 0) {
				System.out.println("짝");
			} else {
				System.out.println(i);
			}

		}

	}

}
