package app;

public class Main {

    private static final double FAHRENHEIT_FREEZING_POINT = 32.0;
    private static final double CELSIUS_CONVERSION_SCALE = 5.0 / 9.0;
    private static final double FAHRENHEIT_CONVERSION_SCALE = 9.0 / 5.0;

    public static void main(String[] args){
        System.out.println("App for temperatures converting.");
        System.out.println("Version 1.0");

        double degreeFToC = 100;
        double degreeCToF = 37.78;
        double celsius = convFahrenheitToCelsius(degreeFToC);
        double fahrenheit = convCelsiusToFahrenheit(degreeCToF);

        System.out.printf("Result: %.2f degrees Fahrenheit is equal to %.2f degrees Celsius.\n", degreeFToC, celsius);
        System.out.printf("Result: %.2f degrees Celsius is equal to %.2f degrees Fahrenheit.\n", degreeCToF, fahrenheit);

    }

    /**
     * Converts a temperature from Fahrenheit to Celsius.
     * Formula: (Fahrenheit - 32) * (5/9)
     *
     * @param degreeFToC The temperature in Fahrenheit
     * @return The temperature in Celsius
     */
    private static double convFahrenheitToCelsius(double degreeFToC){
        return (degreeFToC - FAHRENHEIT_FREEZING_POINT) * CELSIUS_CONVERSION_SCALE;
    }

    /**
     * Converts a temperature from Celsius to Fahrenheit.
     * Formula: (Celsius  * (9/5) + 32)
     *
     * @param degreeCToF The temperature in Celsius
     * @return The temperature in Celsius
     */
    private static double convCelsiusToFahrenheit(double degreeCToF){
        return (degreeCToF * FAHRENHEIT_CONVERSION_SCALE) + FAHRENHEIT_FREEZING_POINT;
    }
}
