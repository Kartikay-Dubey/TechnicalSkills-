package TechnicalSkills;

import java.util.Scanner;

public class DiagonalElemSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Rows : ");
        int rows= sc.nextInt();

        System.out.println("Enter Columns: ");
        int cols = sc.nextInt();

        int A [][] = new int [rows][cols];

        System.out.println("Enter Elements :");
            for (int i=0; i<rows; i++) {
                for (int j=0; j<cols; j++) {
                    A[i][j] = sc.nextInt();

                }
            }

        int sum = 0;
            for (int i=0; i<rows; i++){
                for (int j=0; j<cols; j++){
                    if (i==j){
                        sum = sum + A[i][j];

                    }
                }
            }
            System.out.println("Sum of Diagonal Elements: "+ sum);

    }
}


//Wap 1. to sum of upper diagonal element 
// 2. sum of lower diagonal element 
// 3 . sum of every colum of matrix
//4. sum of every row of matrix