import java.util.Scanner;
public class text{
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hello welcome to my calculator");
        System.out.println("Enter the first number");
        int num1 = scanner.nextInt();
        System.out.println("Enter second number ");
        int num2 =scanner.nextInt();
        int sum = num1+num2;
        System.out.println("You total value is "+sum);
    }
}