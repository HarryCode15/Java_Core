public class CallByValue{
    public static void main(String[] args) {
        int num = 10;
        changeValue(num);
        System.out.println(num);
    }

    public static void changeValue(int num){
        num=100;
    }

}