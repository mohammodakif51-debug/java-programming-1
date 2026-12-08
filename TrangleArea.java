import java.util.Scanner;
public class TrangleArea {
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the number A:");
        int a=input.nextInt();
        System.out.println("Enter the number B:");
        int b=input.nextInt();
        System.out.println("Emter the number C");
        int c=input.nextInt();
        if((a+b)>c&&(b+c)>a&&(c+a)>b){
            int s=(a+b+c)/2;
            double  area=Math.sqrt(s*(s-a)*(s-b)*(s-c));
            System.out.println("The triangle area is:"+area);
        }else{
            System.out.println("Trigle is not found");

        }

        


    }
}
