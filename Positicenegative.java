import java.util.Scanner;
public class Positicenegative{
    public  static void main(String[]args){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your number:");
        int a=input.nextInt();
        // System.out.println("Enter your number:");
        // int b=input.nextInt();
        if(a>0){
            System.out.println("This is positive");
        }else if(a==0){
            System.out.println("Natureal");
        }else{
            System.out.println("This is nagative");
        }
        input.close();
    }
} 