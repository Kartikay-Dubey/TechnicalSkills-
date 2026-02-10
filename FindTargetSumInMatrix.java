package TechnicalSkills;

import java.util.Scanner;

public class FindTargetSumInMatrix {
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
        int targetSum = 20;
        boolean found = false;
        for (int i=0;i<3;i++){
            for (int j=0; j<3; j++) {
                if (arr[i][j] == targetSum) {
                    found = true;
                    break;
                }
            }
            if (found) {
                break;
            }
        }
        
}
