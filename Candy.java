import java.util.Arrays;

public class Candy {
    public int candy(int[] ratings) {
        /*
        so basically the logic to this question is firt we create a array..then we assign each element to 1
        and then we traverse from left to right in the array...and then we keeps incrementing//
        we will store the resulting array...and then we go from right to left and then do the same
        */
        int sum =0;
        int[]arr = new int[ratings.length];
        // for(int i=0;i<arr.length;i++){
        //     arr[i] =1;
        // }
        Arrays.fill(arr,1);
        //filling the array with 1..this is a inbuild method
        for(int i=1;i<arr.length;i++){
            
            if(ratings[i] > ratings[i-1]){
                arr[i] = arr[i-1]+1;
            }
            //now we are moving from left to right...
            //we are appending the higher value

        }
        for(int i = arr.length-2;i>=0;i--){
            if(ratings[i] >ratings[i+1]){
               arr[i] = Math.max(arr[i],arr[i+1]+1);
            }
            //now we are moving from right to left...
            //we are appending the greater value with the present value..appending the max
        }
        for(int i : arr){
            sum+=i;
        }
        return sum;
    }
}
