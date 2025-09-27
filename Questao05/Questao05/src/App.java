import entities.ConversorTemperatura;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println(ConversorTemperatura.celsiusParaFahrenheit(30));
        System.out.println(ConversorTemperatura.celsiusParaKelvin(30));
        System.out.println(ConversorTemperatura.fahrenheitParaCelsius(30));
        System.out.println(ConversorTemperatura.fahrenheitParaKelvin(30));
        System.out.println(ConversorTemperatura.kelvinParaCelsius(30));
        System.out.println(ConversorTemperatura.kelvinParaFahrenheit(30));
    
    }
}
