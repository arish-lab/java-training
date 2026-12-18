import java.util.Scanner;
public class Division {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a size of Matrix: ");
        int n = sc.nextInt();
        int m = sc.nextInt();
        int a[][] = new int[n][m];
        int c= 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.println("Enter value for a(" +i+"X"+j +") :");
                a[i][j] = sc.nextInt();

            }

        }
        int max = a[0][0];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                
                if(a[i][j]>=max){
                    c=a[i][j];
                    max=c;
                }
            }
        }
        System.out.print(c);
        

        

        sc.close();
    }
    
}
