public class WhileLoopExample{
    public static void main(String[] args) {
        int sec = 20;
        while(sec>0){
            System.out.println("You have only "+sec+" sec to execute.");
            sec--;
        }

        // Task1: use while on both loops
        while(sec > 0){
            if(sec%4==0){
                System.out.println("Hello");
                for(int i=1;i<=3;i++){
                    System.out.println("Student"+i);
                }
            }
            sec--;
        }
    }
}