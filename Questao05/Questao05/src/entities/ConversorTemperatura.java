package entities;

public class ConversorTemperatura {
      public static double celsiusParaFahrenheit(double c) {
        return (c * 9/5) + 32;
    }

    public static double fahrenheitParaCelsius(double f) {
        return (f - 32) * 5/9;
    }

    public static double celsiusParaKelvin(double c) {
        return c + 273;
    }

    public static double kelvinParaCelsius(double k) {
        return k - 273;
    }

    public static double fahrenheitParaKelvin(double f) {
        return celsiusParaKelvin(fahrenheitParaCelsius(f));
    }

    public static double kelvinParaFahrenheit(double k) {
        return celsiusParaFahrenheit(kelvinParaCelsius(k));
    }
}

