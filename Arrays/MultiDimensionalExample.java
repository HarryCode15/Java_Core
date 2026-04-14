
public class MultiDimensionalExample {

    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3}, {4, 5, 6}
        };
        // for (int i = 0; i < matrix.length; i++) {
        //     for (int j = 0; j < matrix[i].length; j++) {
        //         System.out.println(matrix[i][j]);
        //     }
        // }

        int[][] matrix1 = new int[2][3];

        matrix1[0][0] = 1;
        matrix1[0][1] = 2;
        matrix1[0][2] = 3;

        matrix1[1][0] = 4;
        matrix1[1][1] = 5;
        matrix1[1][2] = 6;

        for(int [] row: matrix1){
            for(int value:row){
                System.out.println(value+" ");
            }
            System.out.println();
        }

    }
}
