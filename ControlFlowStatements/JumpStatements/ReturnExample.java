public class ReturnExample{

    public static void checknumber(int num){
        if(num<0){
            System.out.println("negative number");
            return;
        }
        System.out.println("Positive number");
    }
    public static void main(String[] args) {
        checknumber(-5);
    }
}