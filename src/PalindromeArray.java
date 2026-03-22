import java.util.HashMap;

public class PalindromeArray {

    public static void main(String[] args){

        int[] arr = new int[]{1,4,5,1};

        // function to make and array Palindrome

        convertIntoPalindrome(arr,4);
    }

    static void convertIntoPalindrome(int[] arr , int len){

        int i=0;
        int j=len-1;
        int count =0;

        while(i<j){

            if(arr[i] < arr[j]){
                arr[i+1] = arr[i]+arr[i+1];
                i++;
                count++;
            }else if(arr[j] < arr[i]){
                arr[j-1] =  arr[j]+arr[j-1];
                j--;
                count++;
            }else{
                i++;j--;
            }
        }

        System.out.println("number of operation required "+count);

    }
}
