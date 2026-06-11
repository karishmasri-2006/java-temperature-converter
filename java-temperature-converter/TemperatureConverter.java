import java.util.Scanner;

public class TemperatureConverter {

    // Celsius to Fahrenheit
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    // Fahrenheit to Celsius
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    // Celsius to Kelvin
    public static double celsiusToKelvin(double celsius) {
        return celsius + 273.15;
    }

    // Kelvin to Celsius
    public static double kelvinToCelsius(double kelvin) {
        return kelvin - 273.15;
    }

    // Fahrenheit to Kelvin
    public static double fahrenheitToKelvin(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9 + 273.15;
    }

    // Kelvin to Fahrenheit
    public static double kelvinToFahrenheit(double kelvin) {
        return (kelvin - 273.15) * 9 / 5 + 32;
    }


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n=== Temperature Converter ===");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");
            System.out.println("3. Celsius to Kelvin");
            System.out.println("4. Kelvin to Celsius");
            System.out.println("5. Fahrenheit to Kelvin");
            System.out.println("6. Kelvin to Fahrenheit");
            System.out.println("7. Exit");

            System.out.print("Choose option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            if (choice == 7) {
                System.out.println("Thank you!");
                break;
            }

            if (choice < 1 || choice > 7) {
                System.out.println("Invalid choice!");
                continue;
            }


            System.out.print("Enter temperature value: ");

            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid temperature!");
                scanner.next();
                continue;
            }

            double value = scanner.nextDouble();
            double result;


            switch (choice) {

                case 1:
                    result = celsiusToFahrenheit(value);
                    System.out.println(value + " °C = " + result + " °F");
                    break;

                case 2:
                    result = fahrenheitToCelsius(value);
                    System.out.println(value + " °F = " + result + " °C");
                    break;

                case 3:
                    result = celsiusToKelvin(value);
                    System.out.println(value + " °C = " + result + " K");
                    break;

                case 4:
                    result = kelvinToCelsius(value);
                    System.out.println(value + " K = " + result + " °C");
                    break;

                case 5:
                    result = fahrenheitToKelvin(value);
                    System.out.println(value + " °F = " + result + " K");
                    break;

                case 6:
                    result = kelvinToFahrenheit(value);
                    System.out.println(value + " K = " + result + " °F");
                    break;
            }
        }

        scanner.close();
    }
}