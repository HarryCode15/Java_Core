public class MethodExample{
    public static void main(String[] args) {
        MethodExample obj1 = new MethodExample();

        obj1.SayHello();
        System.out.println(obj1.DoAdd(12, 13));
        HelloAgain();
    }

    public void SayHello(){
        System.out.println("Hello there User!!");
    }

    public int DoAdd(int num1, int num2){
        return num1+num2;
    }

    public static void HelloAgain(){
        System.out.println("Hello there User Again!!");
    }
}