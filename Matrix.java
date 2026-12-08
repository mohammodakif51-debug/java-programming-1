public class Matrix {
    public static void main(String[]args){
        int a[][]={{12,15,65},{64,3,65},{96,5,2}};
        int b[][]={{64,84,69},{65,9,2},{54,69,4}};
        int c[][]=new int[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                c[i][j]=a[i][j]+b[i][j];
                System.out.println(c[i][j]+"");
            }
            System.out.println();
        }

    }
    
}
