//Given an array A find the return the product array of the same size where the ith element
//of the product arr will be equal to the product oF all the elements divided by ith element of A

//eg 5 1 10 1 arr output will be 10 50 5 50

package TechnicalSkills;

public class ArrayProductDivision {
  public static void main(String[] args) {
    int arr[] = {5,1,10,1};
    int product=1;
    int productArr[]=new int[arr.length];

    for (int i=0; i<arr.length; i++) {
      product=product*arr[i];
    }

    for (int i=0; i<arr.length; i++) {
      productArr[i]=product/arr[i];
    }

    for (int i=0; i<productArr.length; i++) {
      System.out.print(productArr[i]+" ");
    }
  }
}