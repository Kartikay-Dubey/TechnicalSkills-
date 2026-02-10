package TechnicalSkills;

import java.util.Scanner;

public class EveryRowSum {
    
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

    for (int j=0; j<A[0].length; j++) {
        int sum4 = 0;
        for (int i=0; i<A.length; i++) {
            sum4 = sum4+A[j][i];
        }
        System.out.println(sum4);
        }

    }}


