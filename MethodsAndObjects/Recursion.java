public class Recursion{
    public static void main(String[] args) {
        LinePrint(5);
        LinePrint2(5);
    }

    static void LinePrint(int n){
        if(n>0){
            LinePrint(n-1);
            System.out.println(n);
        }
    }
    static void LinePrint2(int n){
        if(n>0){
            System.out.println(n);
            LinePrint(n-1);
        }
    }
}