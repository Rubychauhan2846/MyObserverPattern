import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number to calculate its factorial: ");
        int number = scanner.nextInt();// Example number to calculate factorial
      // int result = factorial(number);
    //20   numDividedBy3(number);
        printPrimeNumbers(number);
     //   System.out.println("Factorial of " + number + " is: " + result);
    }

    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        System.out.println("Calculating factorial of " + n);
        return n * factorial(n - 1);
    }
    public static void numDividedBy3(int n) {

        while(n>0){
            if (n % 3== 0 ) {
            System.out.println("number divisible by 3 " + n);
            }
            n--;
        }
        
    }
    public static void printPrimeNumbers(int n) {
        int count = 1;
        
        while(count<=n){
            for (int i = 1; i <= count; i++) {
                if (count % i == 0 && i != 1 && i != count) {
                    break;
                    
                }
                if (i == count) {
                    System.out.println("Prime number: " + count);
                }
            }
          count ++;
        }
        
    }
}
