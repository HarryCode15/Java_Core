

public class ArrayExample{
    public static void main(String[] args) {
        int [] num = {10,20,30};

        System.out.println(num.length);

        for(int i=0;i<num.length;i++){
            System.out.println(num[i]);
        }

        for(Object elem: num){
            System.out.println(elem);
        }

        int[] number = new int[3];

        number[0] = 40;
        number[1] = 50;
        number[2] = 60;

    }
}