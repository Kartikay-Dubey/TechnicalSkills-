package TechnicalSkills;

import java.util.Scanner;

public class MatrixPrint {
    
    public static void main(String[] args) {
        
         Scanner sc = new Scanner(System.in);

        System.out.println("Enter Rows :");
        int rows= sc.nextInt();

        System.out.println("Enter Colums:");
        int cols= sc.nextInt();

        int arr [][] = new int[rows][cols];
       
        System.out.println("Enter Elements : ");
        for (int i=0;i<3;i++){
            for (int j=0; j<3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        
        System.out.println("Matrix is : ");
        for (int i=0;i<3;i++){
            for (int j=0; j<3; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();             
        }
    }
}


 