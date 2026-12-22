public class Main {
    public static void main(String[] args){
        Car car=new Car("BMW", 2025,4,"Petrol");
        Motorcycle motorcycle=new Motorcycle("Honda",2023,false);
        Truck truck=new Truck("Volvo",2022,15.5,3);

        Driver driver1=new Driver("Sayat","KZ12345");
        Driver driver2=new Driver("Ayan","KZ67676");

        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);

        Vehicle[] vehicles={car,motorcycle,truck};

        for(Vehicle v: vehicles){
            v.startEngine();
            v.displayInfo();
            if(v.getDriver()!=null){
                v.getDriver().displayDriverinfo();
            }
            v.stopEngine();
            System.out.println();
        }
    }
}
