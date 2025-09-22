package Task1_calculator;
import java.util.Scanner;

public class Calculator {
    public static double add (double a ,double b){
        return a+b;
    }
    public static double subtract(double a , double b){
        return a-b;
    }
    public static double multiply(double a, double b){
        return a*b;
    }
    public static double divide(double a,double b){
        if(b==0){
            System.out.println("Error: Cannot divide by zero");
            return 0;
        }
        return a/b;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        boolean running = true;
         while(running){
             System.out.println("which operation you want to do..{ + , - , * , / } ? Or type x to exit");
             String operator = sc.next();

             if(operator.equalsIgnoreCase("x")){
                 running = false;
                 System.out.println("Exiting calculator");
                 break;
             }

             System.out.println("Enter First number: ");
             double a = sc.nextDouble();
             System.out.println("Enter Second number: ");
             double b = sc.nextDouble();
             double result = 0;

             switch (operator){
                 case "+" : result = add(a,b);
                 break;
                 case "-" : result = subtract(a,b);
                 break;
                 case "*" : result = multiply(a,b);
                 break;
                 case "/" : result = divide(a,b);
                 break;
                 default :
                     System.out.println("Invalid Operator");
                     break;
                 }
             System.out.println("Result : "+ result);
             }
         }

    }

