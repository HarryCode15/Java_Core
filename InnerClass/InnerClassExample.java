public class InnerClassExample{
    public static void main(String[] args) {
        outer obj = new outer();

        outer.inner innobj = obj.new inner();
        innobj.display();

        outer1 obj1 = new outer1();

        outer1.inner1 innobj1 = new outer1.inner1();
        innobj1.display();
    }
}

class outer{
    int x=10;
    class inner{
        void display(){
            System.out.println(x);
        }
    }
}
class outer1{
    int x=10;
    static class inner1{
        void display(){
            // System.out.println(x);
            System.out.println("calling from inner class");
        }
    }
}