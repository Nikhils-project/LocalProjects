package confusion;

import java.util.Arrays;

public class Child extends Parent{



    Child(int age){
        super("nahhghjme");
        System.out.println("this is Child class");
    }

    public int[][] generateMatrix(int n) {

        int i=0 , j=0;
        int currentMaxColumn = n-1;
        int currentMaxRow = n-1;
        int count=1;
        int arr[][] = new int[n][n];

        while(currentMaxColumn >= n/2){

            for(int k=j;k<=currentMaxColumn;k++){
                arr[i][k] = count++;
            }

            for(int k=i+1;k<=currentMaxRow;k++){
                arr[k][currentMaxColumn] = count++;
            }

            for(int k=currentMaxColumn-1;k>=j;k--){
                arr[currentMaxRow][k]=count++;
            }

            for(int k=currentMaxRow-1;k>i;k--){
                arr[k][j]=count++;
            }



            i++;
            j++;
            currentMaxColumn--;
            currentMaxRow--;

        }

        return arr;

    }
}
