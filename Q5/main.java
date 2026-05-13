package Q5;
import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        //Entree catgory....
        String en = "";
        double ep = 0.0;
        double eup=0.0;
        System.out.println("Entree...");
        System.out.println("1.Tofu Burger   $3.49 \n2.Cajun Chicken  $4.59 \n3.Buffalo Wings  $3.99 \n4.Rainbow Fillet  $2.99 ");

        System.out.print("\nEnter Your Entree Item :");
        int e = scanner.nextInt();

        System.out.print("Enter Quantity :");
        int eq = scanner.nextInt();

        switch (e) {
            case 1:
                en = "Tofu Burger";
                ep = (eq * 3.49);
                eup=3.49;
                break;

            case 2:
                en = "Cajun Chicken";
                ep = (eq * 4.59);
                eup=4.59;
                break;

            case 3:
                en = "Buffalo Wings";
                ep = (eq * 3.99);
                eup=3.99;
                break;

            case 4:
                en = "Rainbow Fillet ";
                ep = (eq * 2.99);
                eup=2.99;
                break;

            case 0:
                en = "No Entree item";
                eup=0;
                break;

            default:
                System.out.println("Invalid input...!");
                eq=0;
                en="No Entree Dish Choice";



        }


        //Side Dish
        String sn = "";
        double sp = 0.0;
        double sup=0;
        System.out.println("Side Dish....");
        System.out.println("1.Rice Cracker  $0.79 \n2.No-Salt Fries  $0.69 \n3.Zucchini   $1.09 \n4.Brown Rice   $0.59");

        System.out.print("\nEnter Your Side Dish Item :");
        int s = scanner.nextInt();

        System.out.print("Enter Quantity :");
        int sq = scanner.nextInt();

        switch (s) {
            case 1:
                sn = "Rice Cracker";
                sp = (sq * 0.79);
                sup=0.79;
                break;

            case 2:
                sn = "No-Salt Fries";
                sp = (sq * 0.69);
                sup=0.69;
                break;

            case 3:
                sn = "Zucchini";
                sp = (sq * 1.09);
                sup=1.09;
                break;

            case 4:
                sn = "Brown Rice";
                sp = (sq * 0.59);
                sup=0.59;
                break;


            default:
                System.out.println("Invalid input...!");
                sq=0;
                sn="No Side dish Choice";

        }


        //Drink

        String dn = "";
        double dp = 0.0;
        double dup=0;
        System.out.println("Drink....");
        System.out.print("1. Cafe Mocha   $1.99 \n2.Cafe Latte   $1.90\n3. Espresso   $2.49\n4.Oolong Tea   $0.99");

        System.out.print("\nEnter Your Drink Item :");
        int d = scanner.nextInt();

        System.out.print("Enter Quantity :");
        int dq = scanner.nextInt();

        switch (d) {
            case 1:
                dn = "Cafe Mocha";
                dp = (dq * 1.99);
                dup=1.99;
                break;

            case 2:
                dn = "Cafe Latte";
                dp = (dq * 1.90);
                dup=1.90;
                break;

            case 3:
                dn = "Espresso";
                dp = (dq * 2.49);
                break;

            case 4:
                dn = "Oolong Tea";
                dp = (dq * 0.99);
                dup=0.99;
                break;

            case 0:
                dn = "No Drink item";
                break;

            default:
                System.out.println("Invalid input...!");
                dq=0;
                dn="No Drink Choice ";


        }

            System.out.println("----------------------------------------------------------");

            System.out.println("----- MyJava Lo-Fat Burgers-----\n");

            System.out.println("Your Oder....");

            System.out.printf("%-30s %-10s %-20s %-10s%n","item Name","Qty","Unit Price","Price");
            System.out.printf("%-30s %-10d $%-20.2f $%-10.2f%n", en,eq,eup,ep);
            System.out.printf("%-30s %-10d $%-20.2f $%-10.2f%n",sn,sq,sup,sp);
            System.out.printf("%-30s %-10d $%-20.2f $%-10.2f%n",dn,dq,dup,dp);
            System.out.println(" ");
            System.out.printf("Total bill     :$%.2f ",(ep + sp + dp));
            System.out.println("\n----------------------------------------------------------");





    }
}