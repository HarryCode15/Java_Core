enum Day{
    MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY,SATURDAY,SUNDAY
}

public class TestEnum{
    public static void main(String[] args) {
        Day today = Day.TUESDAY;

        switch(today){
            case MONDAY:
                System.out.println("Start of the week");
                break;
            case TUESDAY:
                System.out.println("Second Day");
                break;
            case WEDNESDAY:
                System.out.println("Third Day");
                break;
            case THURSDAY:
                System.out.println("Forth Day");
                break;
            case FRIDAY:
                System.out.println("End of the week");
                break;
            case SATURDAY:
                System.out.println("It's weekends");
                break;
            case SUNDAY:
                System.out.println("It's weekends");
                break;
        }
    }
}