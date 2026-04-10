public class switchExample{
    public static void main(String[] args) {
        String day = "Tuesday";

        switch (day) {
            case "Monday":
                System.out.println("It's Day 1");
                break;
            case "Tuesday":
                System.out.println("It's Day 2");
                break;
            case "Wednesday":
                System.out.println("It's Day 3");
                break;
            case "Thursday":
                System.out.println("It's Day 4");
                break;
            case "Friday":
                System.out.println("It's Day 5");
                break;
            case "Saturday":
                System.out.println("It's Day 6");
                break;
            case "Sunday":
                System.out.println("It's Day 7");
                break;
            default:
                System.out.println("Thats not a Day!");
        }

        // Arrow syntax
        switch (day) {
            case "Monday"->
                System.out.println("It's Day 1");
                
            case "Tuesday"->
                System.out.println("It's Day 2");
                
            case "Wednesday"->
                System.out.println("It's Day 3");
                
            case "Thursday"->
                System.out.println("It's Day 4");
                
            case "Friday"->
                System.out.println("It's Day 5");
                
            case "Saturday"->
                System.out.println("It's Day 6");
                
            case "Sunday"->
                System.out.println("It's Day 7");
                
            default->
                System.out.println("Thats not a Day!");
        }
    }
}