import java.util.Scanner;

public class SuperMercado {

    public static void facturacion() {
        Scanner sc = new Scanner(System.in);

        double totalCompra = 0;
        double totalProductos = 0;
        String respuesta = "";
        boolean membresia = false;
        double descuento;

        System.out.println("Digite el total de la compra");
        totalCompra = sc.nextDouble();

        System.out.println("Digite el total de productos comprados");
        totalProductos = sc.nextDouble();
        sc.nextLine();


        System.out.println("Tiene membresia");
        respuesta = sc.nextLine();

        if (respuesta.equals("si") && totalProductos > 10) {
            membresia = true;
            descuento = totalCompra * 0.15;
            totalCompra = totalCompra - descuento;
                    System.out.println("El total de la compra es" + totalCompra);
        } else if (respuesta.equals("si") && totalProductos < 10) {
            membresia = true;
            descuento = totalCompra * 0.10;
            totalCompra = totalCompra - descuento;
            System.out.println("El total de la compra es" + totalCompra);
        }else if (respuesta.equals("no") && totalProductos < 10) {
            membresia = false;
            descuento = totalCompra * 0.5;
            totalCompra = totalCompra - descuento;
            System.out.println("El total de la compra es" + totalCompra);
        }else if (respuesta.equals("no") && totalProductos < 10) {
            membresia = false;
            totalCompra = totalCompra;
            System.out.println("El total de la compra es y no tiene descuento" + totalCompra);
        }

    }
}
