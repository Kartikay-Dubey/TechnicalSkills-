package TechnicalSkills;

import java.util.Scanner;

public class LowerDiagonalSum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Rows : ");
        int rows=sc.nextInt();

        System.out.println("Enter Columns: ");
        int cols=sc.nextInt();

         int A [][]=new int [rows][cols];
        
        System.out.println("Enter Elements :");
            for (int i=0; i<rows; i++) {
                for (int j=0; j<cols; j++) {
                    A[i][j] = sc.nextInt();

                }
            }

                    int sum2 = 0;
        for (int i=0; i<A.length; i++){
            for (int j=0; j<A[i].length; j++){
                if (i>j){
                    sum2 = sum2 + A[i][j];
                }
            }
        }
        System.out.println(sum2);

    } 
}
        
