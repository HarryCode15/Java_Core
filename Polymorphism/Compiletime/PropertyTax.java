public class PropertyTax{
    public static void main(String[] args) {
        CalculatePropertyTax prop = new CalculatePropertyTax();

        System.out.println(prop.calculateTax(4));
        System.out.println(prop.calculateTax(10000));
        System.out.println(prop.calculateTax(5, 10));
        System.out.println(prop.calculateTax(12000, 20));
    }
}

class CalculatePropertyTax{
    double calculateTax(double areaInSqFt){
        return areaInSqFt*10; // Rs.10
    }
    double calculateTax(int propValuation){
        return propValuation*0.02; // 2% of prop value
    }
    double calculateTax(double areaInSqFt, double ratePerSqFt){
        return areaInSqFt*ratePerSqFt; 
    }
    double calculateTax(double propertyvalue, int serviceCharge){
        return (propertyvalue*0.15)*serviceCharge;
    }
}