public abstract class Vehicle 
{
    private String plateNo;
    private String model;
    private String category;
    private String grade;
    private int year;             
    private int mileage;         
    private String transmission;
    private double dailyRate;
    private double fixed100KmFee;
    private String status;

    public Vehicle(String plateNo, String model, String category, String grade,int year, int mileage, String transmission, double dailyRate, double fixed100KmFee)
    {
        this.plateNo = plateNo;
        this.model = model;
        this.category = category;
        this.grade = grade;
	this.year = year;
        this.mileage = mileage;
        this.transmission = transmission;
        this.dailyRate = dailyRate;
        this.fixed100KmFee = fixed100KmFee;
        this.status = "Available";
    }

    // Abstract method overridden by Car and Bike (Polymorphism)
    public abstract double calculateTotalCost(int days, boolean withDriver);

    // Getters and Setters (Encapsulation)
    public String getPlateNo() 
	{ 
           return plateNo; 
	}
    public String getModel()
	{ 
	   return model; 
	}
    public String getCategory() 
	{ 
	   return category;
	}
    public String getGrade() 
	{ 
	   return grade;
	}
    public int getYear()
        {
           return year;
	}
    public int getMileage()
        {
	   return mileage;
	}
    public String getTransmission()
	{
	   return transmission;
	}
    public double getDailyRate() 
	{ 
	   return dailyRate; 
	}
    public double getFixed100KmFee() 
	{ 
	   return this.fixed100KmFee; 
	}
    public String getStatus() 
	{ 
	   return status; 
	}
    public void setStatus(String status) 
	{ 
	   this.status = status;
	}
}
