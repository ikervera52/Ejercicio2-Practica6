import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    final private static Scanner sc = new Scanner(System.in);
    public static String nombre;
    public static int cantidad, contador;
    public static double precio, iva, resultadoSinIva, resultadoConIva, ivaApagar, sumaSinIva, sumaTotalConIva,sumaTotalIva;
    public static StringBuilder guardado = new StringBuilder();

    public static void main(String[] args) {

        nombreCliente();
        cantidadVeces();

        for ( int i= 1 ; i <= contador; i++) {
            System.out.println("-- Registro de producto " + i + " --");
            cantidadProductos();
            precioProducto();
            sc.nextLine();
            ivaProducto();

            calculo();
            sumaTotalIva();
            guardarResultados();
        }

        imprimirTotal();
        System.out.println(guardado);
    }

    public static void nombreCliente() {
        Pattern patron = Pattern.compile("^[A-Z][a-z]+ [A-Z][a-z]+$");
        System.out.println("--- Identificación --- ");
        System.out.print("Identificate con tu Nombre y Apellido: ");
        nombre = sc.nextLine();

        Matcher m = patron.matcher(nombre);
        if (!m.matches()) {
            System.out.println("Introduce el nombre y el apellido con Mayúsculas en el primer carácter");
            nombreCliente();
        }
    }
    public static void cantidadVeces() {
        try{
            System.out.print("Cuantos productos diferentes quieres registrar: ");
            contador = sc.nextInt();

        } catch (Exception e) {
            System.out.println(e.getClass());
        }
    }

    public static void cantidadProductos() {
        try {
            System.out.print("Cantidad de unidades: ");
            cantidad = sc.nextInt();
            if (cantidad < 0) {
                System.out.println("Introduce un numero positivo");
                cantidadProductos();
            }

        } catch (InputMismatchException e) {
            sc.nextLine();
            System.out.println("Introduce un valor válido");
            cantidadProductos();
        }
        catch (Exception e) {
            System.out.println(e.getClass());
        }

    }
    public static void precioProducto() {
        try {
            System.out.print("Precio de producto: ");
            precio = sc.nextDouble();
            if (precio < 0) {
                System.out.println("Introduce un numero positivo");
                cantidadProductos();
            }
        } catch (InputMismatchException e) {
            sc.nextLine();
            System.out.println("Introduce un valor válido");
            precioProducto();
        }
        catch (Exception e) {
            System.out.println(e.getClass());
        }
    }
    public static void ivaProducto (){
        try {
            System.out.print("Porcentaje de IVA (Normal 21%, reducido 10% superreducido 4%): ");
            String ivaString = sc.nextLine();
            switch (ivaString) {
                case "21" -> iva = (double) 21 / 100;
                case "10" -> iva = (double) 10 / 100;
                case "4" -> iva = (double) 4 / 100;
                default -> {
                    System.out.println("El IVA introducido no es valido");
                    ivaProducto();
                }
            }
        } catch (InputMismatchException e) {
            sc.nextLine();
            System.out.println("Introduce un valor válido");
            ivaProducto();
        }
    }

    public static void calculo(){
        resultadoSinIva = cantidad * precio;
        ivaApagar = resultadoSinIva * iva;
        resultadoConIva = resultadoSinIva + ivaApagar;
    }

    public static void guardarResultados(){
        guardado.append("------------------------------").append("\n").append(cantidad).append(" + ").append(precio).append(" = ").append(resultadoConIva).append("\n")
                .append("TOTAL SIN IVA: ").append(resultadoSinIva).append("\n").append(iva).append(" de ")
                .append(resultadoSinIva).append(" = ").append(ivaApagar).append("\n").append("TOTAL CON IVA: ")
                .append(resultadoConIva).append("\n");
    }

    public static void sumaTotalIva(){
        sumaSinIva += resultadoSinIva;
        sumaTotalIva += ivaApagar;
        sumaTotalConIva += resultadoConIva;
    }

    public static void imprimirTotal(){
        System.out.println("--- Resultado Final ---");
        System.out.println("Nombre: " + nombre + " Fecha: " + LocalDate.now());
        System.out.println("TOTAL SIN IVA: " + sumaSinIva);
        System.out.println("TOTAL DEL IVA A PAGAR: " + sumaTotalIva);
        System.out.println("TOTAL CON IVA: " + sumaTotalConIva);
    }
}

