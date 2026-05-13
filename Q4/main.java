package Q4;
import java.util.Scanner;
public class main {
    public static void main(String[] args){
          Scanner scanner = new Scanner(System.in);
          System.out.print("Enter your Year :");
          int year =scanner.nextInt();

          if((year % 4==0 && year %100 !=0 )||(year % 400==0)){
              System.out.print("Year is a Leap year");

          }
          else{
              System.out.print("Year is a Not a Leap Year");
          }


    }
}
