class ElectricityBill
{
    void calculateBill(int units){
        int bill= units*5;
        System.out.println("calculated Bill:"+bill);
    }
    void calculateBill(int units,double fc){
        double bill= units*5+fc;
        System.out.println("calculated Bill:"+bill);
    }
    void calculateBill(int units,double fc, double rate){
        double bill= units*rate+fc;
        System.out.println("calculated Bill:"+bill);
    }
    public static void main() {
       ElectricityBill obj=new ElectricityBill();
       obj.calculateBill(3);
       obj.calculateBill(3,4.0);
       obj.calculateBill(3,4.0,5.0);
        
    }
}