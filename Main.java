public class Main {
    public static void main(String[] args) {
        BmiCalculator c = new BmiCalculator();
        double[][] data = {{45,170},{60,170},{68,170},{80,170}};
        for (double[] d : data) {
            double bmi = c.calculateBmi(d[0], d[1]);
            System.out.println(d[0] + " kg, " + d[1] + " cm -> " + bmi + " " + c.classify(bmi));
        }
    }
}