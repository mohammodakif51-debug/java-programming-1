import java.util.Scanner;;
public class Small {
    public  static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter The number:");
        int a=sc.nextInt();
        System.out.println("Enter The number:");
        int b=sc.nextInt();
        System.out.println("Enter the numebr:");
        int c=sc.nextInt();
        if((a<b)&&(a<c)){
            System.out.println("A is samll number");
        }else if ((b<a)&&(b<c)){
            System.out.println("Enter The number:");
        }else{
            System.out.println("C is small ");
        }


    }
}
