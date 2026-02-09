import java.util.Arrays;

/*
Write a Java program to find continuous sub array of the given array whose sum is equal to a given number.
For example, If {12, 5, 31, 9, 21, 8} is the given array and 45 is the given number,
then you have to find continuous sub array in this array such that whose elements add up to 45.
In this case, {5, 31, 9} is such sub array whose elements add up to 45.

*/
public class SubArray {
    public static void main(String[] args) {
        int []arr={12, 5, 31, 9, 21, 8};
        int target=45;

        int []arr1=new int[arr.length-3];
          for(int i=0;i<arr.length;i++){
              for(int j=i+1;j<arr.length;j++){
                  for(int k=j+1;k<arr.length;k++){
                      if(arr[i]+arr[j]+arr[k]==target){
                          arr1[0]=arr[i];
                          arr1[1]=arr[j];
                          arr1[2]=arr[k];
                      }
                  }
              }

          }
        System.out.println(Arrays.toString(arr1));

    }
}
/*output:
[5, 31, 9]

*/