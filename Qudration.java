import java.util.Scanner;
public class Qudration {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your number:");
        int a=sc.nextInt();
        System.out.println("Enter your number:");
        int b=sc.nextInt();
        System.out.println("Enter your number:");
        int c=sc.nextInt();
        int d=b*b-4*a*c;
        if(d>0){
            double x1=((-b+Math.sqrt(d))/2*a);
            double x2=((-b-Math.sqrt(d))/2*a);
            System.out.println("The result is :"+x1+x2);
        }else if(d==0){
            double x=-b/2*a;
            System.out.println(x);


        }else{
            System.out.println("Root Imaginara");
        }
        // input.close();

        
    }
}
