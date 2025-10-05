    // Name: Lama Abdulqader Alfathi
	// ID: 445804746
	// Gas KM / Mileage 
            public class lamascarfuelexpense {
            public static void main(String[] args) {

	        String carType1 = "Lexus es"; 
	        int startKms1 = 25300; 
	        int endKms1 = 25570;  
	        double litersUsed1 = 22.8;
	        double pricePerLiter1 = 2.18; 

	        Fuel car1 = new Fuel(carType1, endKms1, startKms1, litersUsed1, pricePerLiter1);

	        int distance1 = car1.calcDistance(startKms1, endKms1);
	        double kmPerLiter1 = car1.calcKmPL(distance1, litersUsed1);
	        double lPer100Km1 = car1.calcLiterP100Km(distance1);
	        double totalCost1 = car1.totalCost();
	        
	        
	        System.out.println("                          ");
	        System.out.println("GAS KM (Mileage) WORKSHEET");
	        System.out.println("                          ");
	        System.out.println("Your Car Type? : " + carType1);
	        System.out.println("Start Km? : " + startKms1);
	        System.out.println("End Km? : " + endKms1);
	        System.out.println("Distance Driven? : " + distance1 + " km");
	        System.out.println("Fuel Used? : " + litersUsed1 + " L");
	        System.out.println("Price per Liter? : " + pricePerLiter1 + " SAR");
	        System.out.println("Km per Liter (Km/L): " + String.format("%.2f", kmPerLiter1));
	        System.out.println("Liters per 100Km (L/100km): " + String.format("%.2f", lPer100Km1));
	        System.out.println("Total Cost: " + String.format("%.2f", totalCost1) + " SAR");
	        System.out.println("Thank You!");
	    }
	}
	class Fuel {
	    private String carType;
	    private int endKms;
	    private int startKms;
	    private double litersUsed;
	    private double pricePerLiter;
	    
	    public Fuel(String carType, int endKms, int startKms, double litersUsed, double pricePerLiter) {
	        this.carType = carType;
	        this.endKms = endKms;
	        this.startKms = startKms;
	        this.litersUsed = litersUsed;
	        this.pricePerLiter = pricePerLiter;
	    }

	    public int calcDistance(int startKms, int endKms) {
	        return endKms - startKms;
	    }

	    public double calcKmPL(int dist, double liters) {
	        return dist / liters;
	    }

	    public double calcLiterP100Km(int dist) {
	        return (litersUsed / dist) * 100;
	    }

	    public double totalCost() {
	        return litersUsed * pricePerLiter;
	    }
	}
