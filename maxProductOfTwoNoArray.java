public class maxProductOfTwoNoArray {
    public static void main(String[] args) {
        int[] arr = {3,4,5,6};
        int n = arr.length;
        int max1 = arr[0];
        int max2 = arr[1];
        int result = 0;
        for(int  i= 2; i< n; i++){
           if(arr[i] > max1){
            max2 = max1;
            max1 = arr[i];
           }
           else if(arr[i] > max2) {
            max2 = arr[i];
           }
        }
        result = (max1 -1)*(max2 -1);
        System.out.println(result);

    }
}
