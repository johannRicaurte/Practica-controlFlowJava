import java.util.Scanner;
public class Parqueadero {
    public static void CalcularPrecio()
    {
        Scanner sc = new Scanner(System.in);

        // Tarifas base por tipo de vehículo
        double tarifaAuto = 5000;
        double tarifaMoto = 3000;
        double tarifaBici = 1000;

        // Solicitar el tipo de vehículo
        System.out.print("Ingrese el tipo de vehículo (auto/moto/bicicleta): ");
        String tipoVehiculo = sc.nextLine().toLowerCase();

        // Solicitar hora de llegada
        System.out.print("Ingrese la hora de llegada (formato 24h, solo la hora): ");
        int horaLlegada = sc.nextInt();

        // Determinar la tarifa base
        double costo = 0;
        switch (tipoVehiculo) {
            case "auto":
                costo = tarifaAuto;
                break;
            case "moto":
                costo = tarifaMoto;
                break;
            case "bicicleta":
                costo = tarifaBici;
                break;
            default:
                System.out.println("Tipo de vehículo no válido.");
                return;
        }

        // Aplicar recargo del 20% si llega después de las 20:00
        if (horaLlegada >= 20) {
            costo = costo * 1.20;
        }

        // Mostrar resultado
        System.out.println("El costo total del parqueo es: $" + costo);

        sc.close();
    }

    }

