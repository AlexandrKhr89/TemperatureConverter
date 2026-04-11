package app;

public class Main {

    public static void main(String[] args){
        System.out.println("App for temperatures converting.");
        System.out.println("Version 1.0");

        double degreeFToC = 100;
        double degreeCToF = 25;
        double celsius = convFahrenheitToCelsius(degreeFToC);
        double fahrenheit = convCelsiusToFahrenheit(degreeCToF);

        String conversion_result = "Result: %.2f degrees Fahrenheit is equal to %.2f degrees Celsius.";
        conversion_result = String.format(conversion_result, degreeFToC, celsius);
        System.out.println(conversion_result);

        String clsToFrtResult = "Result: %.2f degrees Celsius is equal to %.2f degrees Fahrenheit.";
        System.out.println(String.format(clsToFrtResult, degreeCToF, fahrenheit));

    }

    private static double convFahrenheitToCelsius(double degreeFToC){
        return (degreeFToC - 32)* 5 / 9;
    }

    private static double convCelsiusToFahrenheit(double degreeCToF){
        return (degreeCToF * 5 / 9) + 32;
    }
}
