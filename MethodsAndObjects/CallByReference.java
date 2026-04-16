public class CallByReference{
    public static void main(String[] args) {
        test t = new test();
        t.marks = 75;
        changeMarks(t);
        System.out.println(t.marks);

    }

    public static void changeMarks(test s){
        s.marks = 90;
    }

}
class test{
        int marks;
}