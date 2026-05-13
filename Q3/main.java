package Q3;
import java.util.Scanner;
public class main {
    public void main (String[] args){
       Scanner scanner =new Scanner(System.in);
       System.out.print("Enter the powerof 10 :");
       int power=scanner.nextInt();
       switch (power){
           case 6 :
               System.out.print(" number: million ");
               break;

           case 9:
               System.out.print("number : Billion");
               break;

           case 12 :
               System.out.print("number : Trillion ");
               break;

           case 15 :
               System.out.print("number : Quadrillion ");
               break;

           case 18:
               System.out.print("number : Quintillion  ");
               break;

           case 21 :
               System.out.print("number : Sextillion");
               break;

           case 30 :
               System.out.print("Number : Nonillion");
               break;

           case 100:
               System.out.print("Number : Googol");
               break;

           default:
               System.out.print(" no corresponding word");
               break;

       }

    }
}
