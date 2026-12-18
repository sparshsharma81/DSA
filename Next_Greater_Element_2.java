import java.util.Stack;

public class Next_Greater_Element_2{
     public static int[] findNextGreater(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];
        Stack<Integer> stack = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= arr[i]) {
                stack.pop();
            }

            result[i] = stack.isEmpty() ? -1 : stack.peek();


            stack.push(arr[i]);
        }

        return result;
    }
    public int[] nextGreaterElements(int[] nums) {
        int[]num2 = new int[nums.length*2];
        for(int i=0;i<nums.length;i++){
            num2[i] = nums[i];
        }
        for(int i = nums.length;i<num2.length;i++){
            num2[i] = nums[i-nums.length];
        }
        int[] num1 = new int[num2.length];

       num1 = findNextGreater(num2);
       int[] num3 = new int[nums.length];
       for(int i=0;i<nums.length;i++){
        num3[i] = num1[i];
       }
return num3;        
    }
}