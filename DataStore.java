import java.util.ArrayList;

public class DataStore 
{
    public static ArrayList<Vehicle> fleetList = new ArrayList<>();
    public static ArrayList<RentalRecord> rentalList = new ArrayList<>();
    private static boolean initialized =false;

    public static void loadSampleVehicles() 
    {
        if (!initialized) 
	{
            fleetList.add(new Car("WP-CCA-1020", "Suzuki Alto","Hatchback", "Budjet",2018,65000,"Manual",4500,1500));
            fleetList.add(new Car("WP-CAB-1234","Toyota Vitz","Hatchback","Higher",2023,42000,"Auto",5500,2000));
            fleetList.add(new Car("WP-CBF-5678", "Toyota Axio","Sedan","Higher",2015,98000,"Auto",9500,3500));
            fleetList.add(new Car("WP-CAO-9012", "Toyota Land Cruiser","SUV","Higher",2012,180000,"Auto",18000,5000));
            fleetList.add(new Car("WP-PA-3456", "Toyota KDH", "Van", "Higher",2015,150000,"Auto", 14000, 4000));
            fleetList.add(new Bike("WP-BBD-7890", "Honda Dio", "Budget",2018,25000,"Auto", 2500, 1000));
	    fleetList.add(new Bike("WP-BBC-8055","Yamaha FZ-S","Higher",2019,28000,"Manual",3000,1200));
            fleetList.add(new Car("WP-CBL-1122", "Nissan Leaf", "EV", "Budget",2013,80000,"Auto", 7500, 2500));
            initialized =true;
        }
    }
}