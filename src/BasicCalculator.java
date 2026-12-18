import java.util.Scanner;

/**
 * BasicCalculator
 */
public class BasicCalculator {

    public static void main(String[] args) {
        int answer = 0;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first number");
        int num1 = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter the second number");
        int num2 = scanner.nextInt();
        scanner.nextLine();

        System.out.println("enter  from ('add(+)',subtraction('-'),multiply('*'),divide('/')");
        String sign = scanner.nextLine();

        scanner.close();
        if (sign.equals(!(sign.equals("+")) || sign.equals("-") || sign.equals("*") || sign.equals("/"))) {
            System.out.println("invalid input ");
        } else {

            if (sign.equals("+")) {
                answer = addNum(num1, num2);

            } else if (sign.equals("-")) {
                answer = subtractNum(num1, num2);

            } else if (sign.equals("*")) {
                answer = multipyNum(num1, num2);

            } else if (sign.equals("/")) {
                answer = divisionNum(num1, num2);

            } else {
                System.out.println("wrong input");
            }
        }

        System.out.println("answer:" + answer);

    }

    public static int addNum(int num1, int num2) {
        int answer = num1 + num2;
        return answer;
    }

    public static int subtractNum(int num1, int num2) {
        int answer = num1 - num2;
        return answer;
    }

    public static int multipyNum(int num1, int num2) {
        int answer = num1 * num2;
        return answer;
    }

    public static int divisionNum(int num1, int num2) {
        int answer = num1 / num2;
        return answer;
    }
}