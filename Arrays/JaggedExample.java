public class JaggedExample{
    public static void main(String[] args) {
        int [][] arr = new int [3][];

        arr[0] = new int[3];
        arr[1] = new int[2];
        arr[2] = new int[4];

        arr[0][0] = 10;
        arr[0][1] = 20;
        arr[0][2] = 30;

        arr[1][0] = 40;
        arr[1][1] = 50;

        arr[2][0] = 60;
        arr[2][1] = 70;
        arr[2][2] = 80;
        arr[2][3] = 90;

        for(int[] row:arr){
            for(int col:row){
                System.out.print(col+", ");
            }
            System.out.println();
        }

    }
}