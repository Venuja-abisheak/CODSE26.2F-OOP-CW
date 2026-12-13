public class Car extends Vehicle 
{
    public Car(String plateNo,String model,String category,String grade,int year, int mileage,String transmission,double dailyRate,double fixed100KmFee)
    {
        super(plateNo,model,category,grade,year,mileage,transmission,dailyRate,fixed100KmFee);
    }

    //Override
    public double calculateTotalCost(int days, boolean withDriver) 
    {
        double driverFee = 0.0;
        if (withDriver)
	{
            driverFee = 2500.0 * days;
        }
        return getFixed100KmFee() + (days * getDailyRate()) + driverFee;
    }
}
