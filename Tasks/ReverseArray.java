
public class ReverseArray {

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40};

        // for(int i=arr.length-1;i>=0;i--){
        //     System.out.println(arr[i]);
        // }
        int[][] matrix = {
            {1, 2, 3}, {4, 5, 6}
        };

        for (int i = matrix.length - 1; i >= 0; i--) {
            for (int j = matrix[i].length - 1; j >= 0; j--) {
                System.out.println(matrix[i][j]);
            }
        }
    }
}
