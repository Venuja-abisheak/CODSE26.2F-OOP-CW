public class RentalRecord 
{
    private String rentalId;
    private String customerName;
    private String customerPhone;
    private Vehicle vehicle;
    private int days;
    private boolean withDriver;
    private double totalCost;

    public RentalRecord(String rentalId, String customerName, String customerPhone, Vehicle vehicle, int days, boolean withDriver)
    {
        this.rentalId = rentalId;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.vehicle = vehicle;
        this.days = days;
        this.withDriver = withDriver;
        this.totalCost = vehicle.calculateTotalCost(days, withDriver);
    }

    public String getReceiptText() 
    {
        String driverText = withDriver ? "Yes (LKR 2500/day)" : "No";
        return "==========================================\n" +
               "               KWVH RENTALS              \n" +
               "         OFFICIAL RENTAL RECEIPT          \n" +
               "==========================================\n" +
               "Receipt ID   : " + rentalId + "\n" +
               "Customer     : " + customerName + "\n" +
               "Phone        : " + customerPhone + "\n" +
               "Vehicle      : " + vehicle.getModel() + " (" + vehicle.getPlateNo() + ")\n" +
               "Category     : " + vehicle.getCategory() + " - " + vehicle.getGrade() + "\n" +
               "Days         : " + days + "\n" +
               "With Driver  : " + driverText + "\n" +
               "------------------------------------------\n" +
               "1st 100km Fixed : LKR " + vehicle.getFixed100KmFee() + "\n" +
               "Daily Rate      : LKR " + vehicle.getDailyRate() + " x " + days + "\n" +
               "TOTAL COST      : LKR " + totalCost + "\n" +
               "==========================================\n" +
               "Contact: +94 11 234 5678 | Panadura\n";
    }

    public double getTotalCost() 
    {
        return totalCost;
    }
}