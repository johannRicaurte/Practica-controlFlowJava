import java.util.Scanner;

public class Veterinaria {
    public static void asignacion() {
        Scanner sc = new Scanner(System.in);

        String tipoAnimal= "";
        int edad;

        System.out.println("Digite el tipo de animal");
        tipoAnimal= sc.nextLine();

        System.out.println("Digite la edad de su mascota");
        edad = sc.nextInt();
        sc.nextLine();



        if (tipoAnimal.equals("perro") && edad > 5) {

            System.out.println("El Especialista en perros ha sido asignado");
            System.out.println("Se recomienda vacunación adicional");
        } else if (tipoAnimal.equals("perro") && edad < 5 ){
            System.out.println("El Especialista en perros ha sido asignado");
            System.out.println("No se recomienda vacunación adicional");
        }else if (tipoAnimal.equals("gato") && edad < 5 ){
            System.out.println("El Especialista en gatos ha sido asignado");
            System.out.println("No se recomienda vacunación adicional");
        }else if (tipoAnimal.equals("gato") && edad < 5 ){
            System.out.println("El Especialista en gatos ha sido asignado");
            System.out.println("No se recomienda vacunación adicional");
        }else if (tipoAnimal.equals("ave") ){
            System.out.println("El Especialista en aves ha sido asignado");

        }else if (tipoAnimal.equals("otro")){
            System.out.println("El Especialista en aves ha sido asignado");

        }
    }
}