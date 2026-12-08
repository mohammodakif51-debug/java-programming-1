import java.util.Scanner;
public class Bignumber {
    public static void main(String[]args){
        Scanner input=new  Scanner(System.in);
        System.out.println("enter your number:");
        int a=input.nextInt();
        System.out.println("enter your number:");
        int b=input.nextInt();
        System.out.println("enter your number:");
        int c=input.nextInt();
        if(a>b&&a>c){
            System.out.println("A is big number");
        }else if(b>a&&b>c){
            System.out.println("B is big number");
        }
        else{
            System.out.println("C is big number");
        }


        
    }
}
