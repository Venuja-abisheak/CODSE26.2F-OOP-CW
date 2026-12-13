public class Bike extends Vehicle 
{
    public Bike(String plateNo,String model,String grade,int year,int mileage,String transmission,double dailyRate,double fixed100KmFee) 
    {
        super(plateNo,model,"Motorbike",grade,year,mileage,transmission,dailyRate,fixed100KmFee);
    }

    @Override
    public double calculateTotalCost(int days, boolean withDriver) 
    {
        // Motorbikes do not allow a hired driver
        return getFixed100KmFee() + (days * getDailyRate());
    }
}