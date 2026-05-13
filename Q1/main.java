package Q1;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Your First Number :");
        int num1 = scanner.nextInt();

        int min =0;
        System.out.println("Enter Second Number :");
        int num2=scanner.nextInt();
        System.out.println("Enter third Number :");
        int num3=scanner.nextInt();

        if (num2 < num1) {
            if (num2 > num3) {
                min =num3;
            }
            else{
                min=num2;
            }
        }
        else if (num3< num1){
            if (num2 < num3){
                min=num2;
            }
            else{
                min=num3;
            }
        }
        else{
            min=num1;
        }
        System.out.print("Minimum Number is "+min);
    }
}
