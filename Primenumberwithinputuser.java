import java.util.Scanner;
public class Primenumberwithinputuser {
    public static void main(String[]args){
        Scanner input =new Scanner(System.in);
        System.out.println("enter the number:");
        int n=input.nextInt();
        int i,j,count;
        for(i=2;i<=n;i++){
            count=0;
            for(j=1;j<=i;j++){
                if(i%j==0){
                    count++;
                }
            }
            if(count==2){
                System.out.println(i+"");

            }
        }
        input.close();

    }
}



// import java.util.Scanner;

// public class Primenumberwithinputuser {
//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);

//         System.out.println("Enter the number:");
//         int n = input.nextInt();

//         int i, j, count;

//         for (i = 2; i <= n; i++) {
//             count = 0;

//             for (j = 1; j <= i; j++) {
//                 if (i % j == 0) {
//                     count++;
//                 }
//             }

//             if (count == 2) {
//                 System.out.println(i);
//             }
//         }

//         input.close();
//     }
// }
