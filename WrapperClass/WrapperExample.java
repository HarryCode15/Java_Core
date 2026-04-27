public class WrapperExample{
    public static void main(String[] args) {
        int premitiveInt = 42;
        Integer wrapperInt = Integer.valueOf(premitiveInt); //Boxing

        System.out.println("Premitive int: "+premitiveInt);
        System.out.println("Wrapper int: "+wrapperInt);

        String num = "123";
        int parsedInt = Integer.parseInt(num); //unboxing
        System.out.println("Parsed int: "+parsedInt);


        // String num = "ABC";
        // int parseInt = Integer.parseInt(num);  //unboxing
        // System.out.println("Parsed int: "+parsedInt);


        Integer a = 100;
        Integer b = 100;
        System.out.println("a ==b: "+(a==b));
        System.out.println("a.equals(b): "+a.equals(b));
    }
}