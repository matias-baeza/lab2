import java.util.Scanner;

public class DemoPabellonCirugia {

    public static void main(String[] args) {
        DemoPabellonCirugia pabellon = new DemoPabellonCirugia();
        pabellon.procesa();
    }

    public void procesa() {
        Scanner sc = new Scanner(System.in);
        PabellonCirugia[] pabellones = new PabellonCirugia[6];
        for (int i = 0; i < pabellones.length; i++) {
            System.out.println("Ingrese los datos del pabellon " + (i + 1) + ":");
            System.out.print("Numero del pabellon: ");
            int numero = sc.nextInt();
            sc.nextLine();
            System.out.print("Especialidad: ");
            String especialidad = sc.nextLine();

            pabellones[i] = new PabellonCirugia(numero, especialidad);
        }
        for (int i = 0; i < pabellones.length; i++) {
            if (i % 2 == 0) {
                pabellones[i].setEstado(Estado.OCUPADO);
            }
        }
        System.out.println("\nDatos de todos los pabellones:");
        for (int i = 0; i < pabellones.length; i++) {
            System.out.println("Posición " + i + ": " + pabellones[i]);
        }
        System.out.println("\nPabellones iguales:");
        boolean igual = false;
        for (int i = 0; i < pabellones.length; i++) {
            for (int j = i + 1; j < pabellones.length; j++) {
                if (pabellones[i].equals(pabellones[j])) {
                    System.out.println("Iguales en posiciones " + i + " y " + j);
                    igual = true;
                }
            }
        }
        if (!igual) {
            System.out.println("No hay pabellones iguales.");
        }
    }
}