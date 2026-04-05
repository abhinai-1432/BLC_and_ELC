public class CarRentalService {

    public static void main(String[] args) {

        Car c1 = new Car();
        c1.setCarId(1);
        c1.setBrand("Toyota");
        c1.setModel("Innova");
        c1.setRentalPricePerDay(3500);

        Car c2 = new Car();
        c2.setCarId(2);
        c2.setBrand("BMW");
        c2.setModel("X5");
        c2.setRentalPricePerDay(8500);

        System.out.println(c1.getCarId()+" "+c1.getBrand()+" "+c1.getModel()+" "+c1.getRentalPricePerDay());
        System.out.println(c2.getCarId()+" "+c2.getBrand()+" "+c2.getModel()+" "+c2.getRentalPricePerDay());
    }
}