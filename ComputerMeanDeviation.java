import java.util.Scanner;

public class ComputeMeanDeviation {

    public static void main(String[] args) {
        
        
        int n = 10; // As per assignment requirements
        double sum = 0;
        double sumSquare = 0;

        System.out.println("Generating 10 random numbers:");


        for (int i = 0; i < n; i++) {
            
            double num = (int)(Math.random() * 100) + 1;
            System.out.print(num + " ");

            sum += num;                
            sumSquare += Math.pow(num, 2);
        }

       
        double mean = calculateMean(sum, n);
        double deviation = calculateStandardDeviation(sum, sumSquare, n);

        
        System.out.println("\n\n--- Results ---");
        System.out.printf("Mean: %.2f\n", mean);
        System.out.printf("Standard Deviation: %.2f\n", deviation);
    }

    
    public static double calculateMean(double sum, int n) {
        return sum / n;
    }

   
    public static double calculateStandardDeviation(double sum, double sumSquare, int n) {
        double numerator = sumSquare - (Math.pow(sum, 2) / n);
        double variance = numerator / (n - 1);
        return Math.sqrt(variance);
    }
}