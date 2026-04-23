// Here we use method overloading for one method to behave differently based on the parameters provided when the method is called.

public class Main {

    public static void main(String[] args) {
        Calculator cal = new Calculator();

        System.out.println(cal.add(2, 4));
        System.out.println(cal.add(2.32, 4.28));
        System.out.println(cal.add(2, 4, 4));
    }
}

class Calculator {

    int add(int num1, int num2) {
        return num1 + num2;
    }

    double add(double num1, double num2) {
        return num1 + num2;
    }

    int add(int num1, int num2, int num3) {
        return num1 + num2 + num3;
    }
}
