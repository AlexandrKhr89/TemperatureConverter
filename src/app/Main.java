package app;

public class Main {

    public static void main(String[] args){
        System.out.println("App for temperatures converting.");
        System.out.println("Version 1.0");

        double degreeFToC = 100;
        double celsius = convFahrenheitToCelsius(degreeFToC);
        String conversion_result = "Result: %.2f degrees Fahrenheit is equal to %.2f degrees Celsius.";
        conversion_result = String.format(conversion_result, degreeFToC, celsius);
        System.out.println(conversion_result);

    }

    private static double convFahrenheitToCelsius(double degreeFToC){
        return (degreeFToC - 32)* 5 / 9;
    }
}
