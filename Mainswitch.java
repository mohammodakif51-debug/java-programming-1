// import java.util.Scanner;
// public class Main{
//     public static void main(String[]args){
//         Scanner input=new Scanner(System.in);
//         System.out.println("Enter the valu:");
//         int n=input.nextInt('\n');
//         // int sum=0;
//         for(int i=2;i<=n;i+=2){
//             // sum=sum+i;
//             int result=i*3;
//             System.out.println(result);
//         }


//     }
// }

import java.util.Scanner;
public class Mainswitch{
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the valu :");
        int a=input.nextInt();
        System.out.println("Enter the valu:");
        int b=input.nextInt();
        System.out.println("Coise:");
        int Coise=input.nextInt();
        switch (Coise) {
            case 1:
                System.out.println("The result is:"+(a+b));             
                break;
            case 2:
                System.out.println("The result is:"+(a-b));
                break;
            case 3:
                System.out.println("The result is:"+(a*b));
                break;
            case 4:
                if(b!=0){
                    System.out.println("The result is:"+a/b);
                }else{
                    System.out.println("Cannot divide by zero");
                }
                break;        
            default:
                System.out.println("Invalid choice");
                break;
        }
        input.close();


    }
}
