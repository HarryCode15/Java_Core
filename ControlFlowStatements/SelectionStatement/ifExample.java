
public class ifExample {

    public static void main(String[] args) {
        int age1 = 23;
        if (age1 >= 12) {
            System.out.println("You are old enough to vote.");
        } else {
            System.out.println("You are not eligible to vote, wait for your turn.");
        }

        // else if
        int mark = 75;
        if (mark >= 90) {
            System.out.println("Your grade is A.");
        } else if (mark >= 70) {
            System.out.println("Your grade is B.");
        } else if (mark >= 60) {
            System.out.println("Your grade is C.");
        } else {
            System.out.println("You FAILED!");
        }

        // Nested if-else
        int age = 16;
        boolean hasLicense = true;

        if (age > 18) {
            if (hasLicense) {
                System.out.println("You can drive.");
            }
        } else {
            System.out.println("You are under age.");
        }

        // Ternary Statements
        String result = age >= 18 ? "You are old enough to vote." : "You are not old enough to vote.";
        System.out.println(result);

        String result1 = (mark >= 90) ? "Your grade is A." : (mark >= 70) ? "Your grade is B." : (mark >= 60) ? "Your grade is C." : "Your are FAILED!";
        System.out.println(result1);

        // Task1
        int year = 1900;
        if((year%4==0&&year%100!=0)||(year%400==0)){
            System.out.println("It is a Leap year.");
        }else{
            System.out.println("It is not a leap year.");
        }

        boolean isLeapYear = ((year%4==0&&year%100!=0)||(year%400==0));
        System.out.println(isLeapYear ? "Is Leap Year.":"Is Not a Leap Year.");
    }
}
