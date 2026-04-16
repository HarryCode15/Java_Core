public class FactorialUsingRecursion{
    public static void main(String[] args) {
        
        System.out.println(Factorial(6));
    }

    static int Factorial(int num){
        if(num == 0) return 1;
        return num*Factorial(num-1);
    }
}