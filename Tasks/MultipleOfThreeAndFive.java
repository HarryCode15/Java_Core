public class MultipleOfThreeAndFive{
    public static void main(String[] args) {
        // 3 - fizz
        // 5 - buzz
        // 3 & 5 - fizzBuzz
        int num = 20;

        for (int i = 1; i <= num; i++) {
            if((i%3==0)&&(i%5==0)){
                System.out.println(i+"FizzBuzz");
            }else if((i==3)||(i%3==0)){
                System.out.println(i+"Fizz");
            }else if((i==5)||(i%5==0)){
                System.out.println(i+"Buzz");
            }else{
                System.out.println(i);
            }

        }
    }
}