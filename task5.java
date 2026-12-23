import java.util.*;
import java.util.Scanner;

public class miniCalculator {
    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      int number1 = 0;
      int number2 = 0;
      char mathOperation = ' ';

      while (true) {
        try {
          System.out.println("Enter number 1: ");
          String raw1 = input.nextLine();
          number1 = Integer.parseInt(raw1.trim());

          System.out.println("Enter number 2: ");
          String raw2 = input.nextLine();
          number2 = Integer.parseInt(raw2.trim());

          break;

        } catch (NumberFormatException e) {
          System.out.println("Error! Not a number.");
        }
      }
      
      while (true) {
        System.out.println("Enter an operation (+,-, /,*)");
        mathOperation = input.next().charAt(0);

        if ("+-/*".indexOf(mathOperation) == -1) {
          System.out.println("Operation error!" + "\n" +
          "Please select from the options provided: +,-, /,*");
      } else {
        break;
      }
      }

      if (mathOperation == '+') {
        try {
          System.out.println("= " + Math.addExact(number1, number2));
        } catch (ArithmeticException e) {
            System.out.println("Error! Integer overflow.");
        }

      } else if (mathOperation == '-') {
        try {
          System.out.println("= " + Math.subtractExact(number1, number2));
        } catch (ArithmeticException e) {
          System.out.println("Error! Integer overflow.");
        }

      } else if (mathOperation == '/') {
        try {
          if (number1 == Integer.MIN_VALUE && number2 == -1) {
            throw new ArithmeticException("overflow");
          }
          System.out.println("= " + (number1 / number2));
        } catch (ArithmeticException e) {
          if ("overflow".equals(e.getMessage())) {
            System.out.println("Error! Integer overflow.");
          } else {
            System.out.println("Error! Division by 0.");
          }
        }

      }else if (mathOperation == '*') {
        try {
          System.out.println("= " + Math.multiplyExact(number1, number2));
        } catch (ArithmeticException e) {
            System.out.println("Error! Integer overflow.");
        }
      }
    }
}
