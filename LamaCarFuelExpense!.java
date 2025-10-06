
//Name: Lama Abdulqader Alfathi
//Project: Gas Mileage Worksheet
//ID: 445804746

package fuelproject;

public class LamaCarFuelExpense {
 public static void main(String[] args) {

     String carType1 = "Lexus ES";
     int startKms1 = 25300;
     int endKms1 = 25570;
     double litersUsed1 = 22.8;
     double pricePerLiter1 = 2.18;

     Fuel car1 = new Fuel(carType1, endKms1, startKms1, litersUsed1, pricePerLiter1);

     int distance1 = car1.calcDistance(startKms1, endKms1);
     double kmPerLiter1 = car1.calcKmPL(distance1, litersUsed1);
     double lPer100Km1 = car1.calcLiterP100Km(distance1);
     double totalCost1 = car1.totalCost();

      System.out.println("==============================================================================");
     System.out.println("                                  GAS MILEAGE                                  ");
     System.out.println("===============================================================================");
     System.out.println("Car Type       Start Km    End Km      Distance    Km/L    L/100km    Cost (SAR)");
     System.out.println("-------------------------------------------------------------------------------");
     System.out.printf("%-13s %-11d %-11d %-11d %-8.2f %-10.2f %.2f%n",
             carType1, startKms1, endKms1, distance1, kmPerLiter1, lPer100Km1, totalCost1);
     System.out.println("-------------------------------------------------------------------------------");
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