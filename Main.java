import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Nombre del huésped:");
        String nombre = sc.nextLine();

        System.out.println("Número de noches:");
        int noches = sc.nextInt();

        System.out.println("Tipo de habitación (1.Simple 2.Suite 3.Familiar):");
        int opcion = sc.nextInt();

        Hotel h = null; // 🔥 POLIMORFISMO

        switch(opcion){
            case 1:
                h = new HabitacionSimple("H001", noches);
                break;
            case 2:
                h = new Suite("H002", noches);
                break;
            case 3:
                System.out.println("Cantidad de personas:");
                int personas = sc.nextInt();
                h = new HabitacionFamiliar("H003", noches, personas);
                break;
        }

        System.out.println("\n--- FACTURA ---");
        System.out.println("Cliente: " + nombre);
        System.out.println("Noches: " + noches);

        h.mostrarDetalle();

        double subtotal = h.calcularHospedaje();
        double iva = subtotal * 0.15;
        double total = subtotal + iva;

        System.out.println("Subtotal: " + subtotal);
        System.out.println("IVA: " + iva);
        System.out.println("TOTAL: " + total);
    }
}