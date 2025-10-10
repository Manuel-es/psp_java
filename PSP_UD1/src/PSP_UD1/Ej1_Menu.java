package PSP_UD1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Ej1_Menu {

	public static void ejecutarComando(String comando) {
		try {
			ProcessBuilder pb = new ProcessBuilder("bash", "-c", comando);
			pb.redirectErrorStream(true);
			Process proceso = pb.start();

			BufferedReader lector = new BufferedReader(new InputStreamReader(proceso.getInputStream()));
			String linea;
			while ((linea = lector.readLine()) != null) {
				System.out.println(linea);
			}

			proceso.waitFor();
		} catch (IOException | InterruptedException e) {
			System.out.println("Error al ejecutar el comando: " + e.getMessage());
		}
	}

	public static void mostrarMenu() {
		System.out.println("1. uname -a        → Información completa del sistema");
		System.out.println("2. hostnamectl     → Información del host");
		System.out.println("3. lscpu           → Información de la CPU");
		System.out.println("4. timedatectl     → Fecha y hora del sistema");
		System.out.println("5. Salir");
		System.out.print("Seleccione una opción: ");
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int opcion;

		do {
			mostrarMenu();
			opcion = scanner.nextInt();
			scanner.nextLine();

			switch (opcion) {
			case 1:
				ejecutarComando("uname -a");
				break;
			case 2:
				ejecutarComando("hostnamectl");
				break;
			case 3:
				ejecutarComando("lscpu");
				break;
			case 4:
				ejecutarComando("timedatectl status");
				break;
			case 5:
				System.out.println("Saliendo del programa...");
				break;
			default:
				System.out.println("Opción no válida. Intente nuevamente.");
			}

			System.out.println();

		} while (opcion != 5);

		scanner.close();
	}
}