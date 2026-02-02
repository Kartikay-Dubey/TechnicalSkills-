//Given an array Count number of elements having at least one element greater than itself

<<<<<<< HEAD:CountElementsWithGreaterValue.java
=======

>>>>>>> ab95a994941022bb189dc90e194e8d5447672303:Question.java
//Steps : 1- Iterate and find the max element
//2- Iterate and get number of elements that are not euqal to max
//3- Increment the Counter


package TechnicalSkills;

public class CountElementsWithGreaterValue {
  public static void main(String[] args) {
    int arr[] = {2,3,5,6,0,8};
    int max=0;
    int count=0;

    for (int i=0; i<arr.length; i++) {
      if (arr[i]>max) {
        max=arr[i];
      }
    }

    for (int i=0; i<arr.length; i++) {
      if (arr[i]!=max) {
        count++;
      }
    }

<<<<<<< HEAD:CountElementsWithGreaterValue.java
    System.out.println("Count: "+count);
=======
    System.out.println("Count: " + count);
>>>>>>> ab95a994941022bb189dc90e194e8d5447672303:Question.java
  }
}
