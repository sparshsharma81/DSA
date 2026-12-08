public class Sum_of_Square_numbers{
    public boolean judgeSquareSum(int c) {
        //a+b sq = asq + b sq + 2ab
        //asq + b sq = a+b sq - 2ab
        //c + 2ab = a + b sq
        int n1 = (int)Math.sqrt(c) +2;
        int[] arr = new int[n1];
        for(int i=0;i<n1;i++){
            arr[i] = (i) * (i);
        }
        // for(int i : arr)System.out.print(i + " ");
        HashSet<Integer>h1 = new HashSet<>();
        for(int i : arr)h1.add(i);

        for(int i =0;i<arr.length;i++){
           if(h1.contains(c - arr[i]))return true;
        }
        return false;
}
}