import java.util.Scanner;

public class Parking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] parking = new int[3][5]; // 3 plantas (filas), 5 plazas (columnas)

        // 1. Pedir estado de cada plaza (0 = libre, 1 = ocupada) y validar
        for (int planta = 0; planta < 3; planta++) {
            for (int plaza = 0; plaza < 5; plaza++) {
                int estado;
                do {
                    System.out.print("Planta " + (planta + 1) + ", plaza " + (plaza + 1) + " (0=libre, 1=ocupada): ");
                    estado = sc.nextInt();
                    if (estado != 0 && estado != 1) {
                        System.out.println("Valor no válido. Introduce 0 o 1.");
                    }
                } while (estado != 0 && estado != 1);
                parking[planta][plaza] = estado;
            }
        }

        int totalLibres = 0;
        int totalOcupadas = 0;
        int mejorPlanta = 0;
        int maxLibresPlanta = -1;

        System.out.println("\n--- Estado del aparcamiento ---");

        // 2. Mostrar estado de cada planta y sus plazas libres
        for (int planta = 0; planta < 3; planta++) {
            int libresPlanta = 0;
            System.out.print("Planta " + (planta + 1) + ": ");

            for (int plaza = 0; plaza < 5; plaza++) {
                System.out.print(parking[planta][plaza] + " ");
                if (parking[planta][plaza] == 0) {
                    libresPlanta++;
                }
            }

            int ocupadasPlanta = 5 - libresPlanta;
            totalLibres += libresPlanta;
            totalOcupadas += ocupadasPlanta;

            System.out.println("-> Libres: " + libresPlanta);

            if (libresPlanta > maxLibresPlanta) {
                maxLibresPlanta = libresPlanta;
                mejorPlanta = planta + 1;
            }
        }

        // 3. Mostrar total de plazas libres y ocupadas
        System.out.println("\nTotal plazas libres: " + totalLibres);
        System.out.println("Total plazas ocupadas: " + totalOcupadas);

        // 4. Indicar la planta con más plazas libres
        System.out.println("Planta con más plazas libres: Planta " + mejorPlanta + " (" + maxLibresPlanta + " libres)");
int libres = 0;
        int ocupadas = 0;

        for (int planta = 0; planta < parking.length; planta++) {
            for (int plaza = 0; plaza < parking[planta].length; plaza++) {
                if (parking[planta][plaza] == 0) {
                    libres++;
                } else {
                    ocupadas++;
                }
            }
        }

        System.out.println("\n--- Resumen del parking (3x5) ---");
        System.out.println("Plazas libres:   " + libres);
        System.out.println("Plazas ocupadas: " + ocupadas);
        sc.close();

    }
}