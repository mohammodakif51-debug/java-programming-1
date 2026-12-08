import java.util.Scanner;

public class Evenodd {
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your number");
        int i=input.nextInt();
        if(i%2==0){
            System.out.println("Even");
        }else{
            System.out.println("Odd");
        }
    }
}
