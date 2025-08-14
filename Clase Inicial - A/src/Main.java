import javax.xml.transform.Source;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Factura factura = new Factura();
        CalculoFactura calculoFactura = new CalculoFactura();

        // Input de datos
        System.out.print("Ingrese la fecha (dd/mm/aaaa): ");
        factura.setFecha(input.nextLine());

        System.out.print("Ingrese el número de factura: ");
        factura.setNroFactura(Long.parseLong(input.nextLine()));

        System.out.print("Ingrese la razón social del cliente: ");
        factura.setRazonSocial(input.nextLine());

        System.out.print("Ingrese el CUIT del cliente: ");
        factura.setCuitCliente(Long.parseLong(input.nextLine()));

        // Tipo de pago
        System.out.println("Ingrese un método de pago [C/TC/TD]: ");
        String tipoPago = tipoPago = input.nextLine();
        while (!tipoPago.equals("C") && !tipoPago.equals("TC") && !tipoPago.equals("TD")) {
            System.out.println("Ingrese un método de pago válido [C/TC/TD]: ");
            tipoPago = tipoPago = input.nextLine();
        }
        factura.setTipoPago(tipoPago);

        // articulos
        System.out.println("Ingrese cuantos artículos va a facturar: ");
        int cantArticulos = cantArticulos = Integer.parseInt(input.nextLine());
        while (cantArticulos <= 0) {
            System.out.println("Ingrese cuantos artículos va a facturar: ");
            cantArticulos = Integer.parseInt(input.nextLine());
        }
        factura.setItemsFactura(new String[cantArticulos][5]);


        System.out.println("\nArtículos a Facturar:");
        double total = 0;

        for (int i = 0; i < cantArticulos; i++) {
            String codigoArticulo;
            String[] articuloEncontrado = null;

            // Validar código de artículo
            do {
                System.out.print("Ingrese el código del artículo #" + (i + 1) + ": ");
                codigoArticulo = input.nextLine().trim();

                for (String[] art : calculoFactura.getArticulos()) {
                    if (art[0].equals(codigoArticulo)) {
                        articuloEncontrado = art;
                        break;
                    }
                }

                if (articuloEncontrado == null) {
                    System.out.println("El código ingresado es incorrecto. Intente nuevamente.");
                }
            } while (articuloEncontrado == null);

            // Guardar datos en la matriz
            factura.getItemsFactura()[i][0] = articuloEncontrado[0]; // Código
            factura.getItemsFactura()[i][1] = String.valueOf(i + 1);  // Ítem
            factura.getItemsFactura()[i][2] = articuloEncontrado[1];  // Denominación
            factura.getItemsFactura()[i][3] = articuloEncontrado[2];  // Precio Unitario

            // Pedir cantidad
            double cantidad;
            if (articuloEncontrado[3].equalsIgnoreCase("U")) {
                System.out.print("Ingrese cantidad (entero): ");
                cantidad = Integer.parseInt(input.nextLine());
            } else {
                System.out.print("Ingrese cantidad (decimal permitido): ");
                cantidad = Double.parseDouble(input.nextLine());
            }
            factura.getItemsFactura()[i][4] = String.valueOf(cantidad); // Cantidad

            // Calcular subtotal
            double precioUnitario = Double.parseDouble(articuloEncontrado[2]);
            double subtotal = precioUnitario * cantidad;
            total += subtotal;
        }
        factura.setMontoTotalItems(total);

        // F - Recargo
        double recargo = 0;
        if (tipoPago.equals("TC")){
            recargo = total * 0.10;
        } else if (tipoPago.equals("TD")){
            recargo = total * 0.05;
        }
        factura.setRecargo(recargo);

        // G - Monto Final
        double totalFinal = total + recargo;
        factura.setMontoFinal(totalFinal);

        System.out.println(factura);

        // impresion
        System.out.println("\n=== FACTURA ===");
        System.out.println("Cliente: " + factura.getRazonSocial());
        System.out.println("Fecha: " + factura.getFecha());
        System.out.println("Número: " + factura.getNroFactura());
        System.out.println("Tipo de pago: " + factura.getTipoPago());
        System.out.println();

        // Encabezado de tabla
        System.out.printf("%-8s %-5s %-20s %-10s %-10s %-10s%n",
                "Código", "Ítem", "Denominación", "Precio", "Cantidad", "Subtotal");

        // Filas de la tabla
        for (int i = 0; i < factura.getItemsFactura().length; i++) {
            String codigo = factura.getItemsFactura()[i][0];
            String item = factura.getItemsFactura()[i][1];
            String denominacion = factura.getItemsFactura()[i][2];
            double precio = Double.parseDouble(factura.getItemsFactura()[i][3]);
            double cantidad = Double.parseDouble(factura.getItemsFactura()[i][4]);
            double subtotal = precio * cantidad;

            System.out.printf("%-8s %-5s %-20s %-10.2f %-10.2f %-10.2f%n",
                    codigo, item, denominacion, precio, cantidad, subtotal);
        }

        // Totales
        System.out.println();
        System.out.printf("%-45s %-10.2f%n", "Total Ítems:", factura.getMontoTotalItems());
        System.out.printf("%-45s %-10.2f%n", "Recargo:", factura.getRecargo());
        System.out.printf("%-45s %-10.2f%n", "Total Final:", factura.getMontoFinal());

    }
}