public class BmiCalculator {

    public double calculateBmi(double weightKg, double heightCm) {
        if (weightKg < 20.0 || weightKg > 300.0) {          
            throw new IllegalArgumentException("Weight must be 20.0-300.0 kg"); 
        }
        if (heightCm < 100.0 || heightCm > 250.0) {         
            throw new IllegalArgumentException("Height must be 100.0-250.0 cm"); 
        }
        double h = heightCm / 100.0;
        double bmi = weightKg / (h * h);
        return Math.round(bmi * 10.0) / 10.0;               
    }                                                        

    public BmiCategory classify(double bmi) {
        if (bmi < 18.5) {                                    
            return BmiCategory.UNDERWEIGHT;                  
        } else if (bmi < 23.0) {                             
            return BmiCategory.NORMAL;                       
        } else if (bmi < 25.0) {                             
            return BmiCategory.OVERWEIGHT;                   
        } else {
            return BmiCategory.OBESE;                        
        }
    }                                                        
}