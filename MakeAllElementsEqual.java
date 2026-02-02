//Given an integer of size n, in one second you can increase  the value of one element  by 1. 
// Find the minimum number of seconds required to make all elements equal.

import java.util.Scanner;
public class MakeAllElementsEqual {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n=scanner.nextInt();
        System.out.println("Enter the elements of array:");
        int[] arr = new int[n];
        for (int i=0; i<n; i++) {
            arr[i] = scanner.nextInt();
        }
        int max=arr[0];
        for (int i=1; i<n; i++) {
            if (arr[i]>max) {
                max=arr[i];
            }
        }
        int seconds=0;
        for (int i=0; i<n; i++) {
            seconds= seconds+(max-arr[i]);
        }
        System.out.println("Time taken to make all elements equal :" +seconds);
        scanner.close();
    }
}

//Observation :-
//To minimize the time make all elements equal to the max element in the array

// Steps :
//Find the max element in the array
//For every element calculate how much it needs to be increase to reach the maximum 
// Sum all those differences 
