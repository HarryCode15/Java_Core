public class TryKeywordExample{
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            System.out.println(a/b);
        } catch (ArithmeticException e) {
            System.out.println("Cannot Divide by Zero: "+e.getMessage());
        }catch(Exception e){
            System.out.println("An Error occured!!");
        }
        System.out.println("Program Continues...");
    }
}

