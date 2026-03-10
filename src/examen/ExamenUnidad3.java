package examen;

import java.util.Scanner;

public class ExamenUnidad3 {

	public static void main(String[] args) {

		// Nuevo scanner
		Scanner reader = new Scanner(System.in);

		// Matriz de 6 filas y 10 columnas
		char[][] sala = new char[6][10];

		// Para inicializar los valores de la sala a "L"
		for (int i = 0; i < sala.length; i++) {
			for (int j = 0; j < sala[i].length; j++) {
				sala[i][j] = 'L';
			}
		}

		// Se inicializa en false para que funcione mientras esté así
		boolean salir = false;

		// Menú para repetir hasta que el usuario quiera
		while (!salir) {
			mostrarMenu();
			int opcion = leerEnteroSeguro(reader, "Elige una opción:");

			// Para elegir entre las opciones del menú
			switch (opcion) {
			case 1:
				pintarSala(sala);
				break;
			case 2:
				gestionarReservaSuelto(reader, sala);
				break;
			case 3:
				gestionarReservaGrupo(reader, sala);
				break;
			case 4:
				confirmarReservas(sala);
				System.out.println("Reservas confirmadas (R -> 0).");
				break;
			case 5:
				cancelarReservas(sala);
				System.out.println("Reservas canceladas (R -> L).");
				break;
			case 6:
				mostrarEstadisticas(sala);
				break;
			case 7:
				salir = true;
				System.out.println("Fin del proceso");
				break;
			default:
				System.out.println("Opción no válida, nténtelo de nuevo.");
			}
		}
		// Cerrar scanner
		reader.close();
	}

	// Para pintar la sala en un formato tabla
	static void pintarSala(char[][] sala) {

		System.out.println(" --- ESTADO DE LA SALA ---");

		// Encabezado con número de columna
		System.out.print("  ");
		for (int j = 0; j < sala[0].length; j++) {
			System.out.print(j + " ");
		}
		System.out.println();

		for (int i = 0; i < sala.length; i++) {

			// Número de fila al inicio de cada línea
			System.out.print(i + " ");

			for (int j = 0; j < sala[i].length; j++) {

				// Estado de cada asiento
				System.out.print(sala[i][j] + " ");
			}
			System.out.println();
		}
	}

	// Función para saber si la posición puesta es válida
	static boolean esPosicionValida(char[][] sala, int fila, int columna) {

		return fila >= 0 && fila < sala.length && columna >= 0 && columna < sala[0].length;
	}

	// Función para saber cuantos asientos de un tipo hay
	static int contarEstado(char[][] sala, char estado) {

		// Variable para contar cuantos asientos de ese tipo hay
		int contador = 0;

		// Para recorrer la sala
		for (int i = 0; i < sala.length; i++) {
			for (int j = 0; j < sala[i].length; j++) {
				if (sala[i][j] == estado) {
					contador++;
				}
			}
		}
		return contador;
	}

	// Función para reservar un asiento
	static boolean reservarAsiento(char[][] sala, int fila, int columna) {

		// Primero hay que saber si la posición es válida
		if (esPosicionValida(sala, fila, columna)) {
			// Reserva si está libre
			if (sala[fila][columna] == 'L') {

				sala[fila][columna] = 'R';
				return true; // Devuelve true si la operación se puede hacer
			}
		}
		return false; // False si no se puede
	}

	// Función para reservar un grupo en fila
	static int[] reservarGrupoEnFila(char[][] sala, int fila, int numeroPersonas) {

		// Validación inicial
		if (fila < 0 || fila >= sala.length || numeroPersonas <= 0 || numeroPersonas > sala[0].length) {
			return null; // Devuelve null si no lo encuentra o hay error
		}

		// Variable para contar cuantos asientos seguidos hay
		int asientosConsecutivos = 0;

		// Variable para saber si hay asientos o no
		int colInicio = -1;

		// Busca en esa fila un bloque de asientos consecutivos libres
		for (int j = 0; j < sala[fila].length; j++) {
			if (sala[fila][j] == 'L') {
				if (asientosConsecutivos == 0) {
					colInicio = j;
				}
				asientosConsecutivos++;

				// Si encuentra el número necesario de asientos para cada persona
				if (asientosConsecutivos == numeroPersonas) {

					// Los cambia a reservados
					for (int k = colInicio; k <= j; k++) {

						sala[fila][k] = 'R';
					}
					// Devuelve el array
					return new int[] { colInicio, j };
				}
			} else {
				// Si no, ya no hay ese número de asientos disponibles juntos
				asientosConsecutivos = 0;

			}
		}
		// Devuelve null si termina la fila y no lo encuentra
		return null;
	}

	// Función que convierte todas las 'R' en '0'
	static void confirmarReservas(char[][] sala) {

		for (int i = 0; i < sala.length; i++) {

			for (int j = 0; j < sala[i].length; j++) {

				if (sala[i][j] == 'R') {

					sala[i][j] = '0';
				}
			}
		}
	}

	// Hace lo mismo que la anterior solo que cambia las 'R' por 'L'
	static void cancelarReservas(char[][] sala) {

		for (int i = 0; i < sala.length; i++) {

			for (int j = 0; j < sala[i].length; j++) {

				if (sala[i][j] == 'R') {

					sala[i][j] = 'L';
				}
			}
		}
	}

	// Función que muestra las estadísticas
	static void mostrarEstadisticas(char[][] sala) {

		// Variable para contar los asientos libres
		int libres = contarEstado(sala, 'L');

		// Variable para contar los asientos reservados
		int reservados = contarEstado(sala, 'R');

		// Variable para contar los asientos ocupados
		int ocupados = contarEstado(sala, '0');

		// Variable para contar cuantos asientos hay
		int totalAsientos = sala.length * sala[0].length;

		// Porcentaje de asientos ocupados real(0) respecto al total
		double porcentaje = (ocupados / totalAsientos) * 100.0;

		// Variable para saber qué fila tiene más asientos ocupados
		int filaMaxOcupados = -1;

		// Variable para contar los asientos de las filas y saber cuál tiene más
		// ocupados
		int maxOcupados = -1;

		// Variable para contar los asientos ocupados en las filas
		int ocupadosEnEstaFila;

		// Búsqueda de la fila con más ocupados
		for (int i = 0; i < sala.length; i++) {

			ocupadosEnEstaFila = 0;

			// Para recorrer la sala y saber cuáles están ocupados
			for (int j = 0; j < sala[i].length; j++) {

				// Si esncuentra asientos ocupados los va sumando
				if (sala[i][j] == '0') {

					ocupadosEnEstaFila++;
				}
			}

			// Si hay mas ocupasdos en esa fila qe el máximo se establece como la fila con
			// más ocupados
			if (ocupadosEnEstaFila > maxOcupados) {
				maxOcupados = ocupadosEnEstaFila;
				filaMaxOcupados = i;
			}
		}

		// Menú para mostrar las estadísticas
		System.out.println("  --- ESTADÍSTICAS ---    ");
		System.out.println("Asientos Libres: " + libres);
		System.out.println("Asientos Reservados: " + reservados);
		System.out.println("Asientos Ocupados: " + ocupados);
		System.out.println("Porcentaje de ocupación real: " + porcentaje);

		// Si tiene más asientos ocupados que 0
		if (maxOcupados > 0) {

			System.out.println("Fila con más ocupados: " + filaMaxOcupados + " (con " + maxOcupados + " asientos)");
		} else {

			// Si no seimprime que no tiene asientos ocupados
			System.out.println("Fila con más ocupados: Ninguna (0 asientos ocupados en total)");
		}
	}

	// Función que muestra el menú
	static void mostrarMenu() {
		System.out.println("   ---TEATRO---  ");
		System.out.println("1. Mostrar sala");
		System.out.println("2. Reservar asiento suelto");
		System.out.println("3. Reservar grupo en una fila");
		System.out.println("4. Confirmar reservas (R->0)");
		System.out.println("5. Cancelar reservas (R->L)");
		System.out.println("6. Estadísticas");
		System.out.println("7. Salir");
	}

	// Función que maneja la lógica de gestionarReserva
	static void gestionarReservaSuelto(Scanner reader, char[][] sala) {

		System.out.println("Introduce fila y columna separados por coma. Ejemplo: (2, 7): ");
		String entrada = reader.nextLine();

		// Si no funciona te dice que está mal
		try {
			String[] partes = entrada.split(",");
			int fila = Integer.parseInt(partes[0].trim());
			int columna = Integer.parseInt(partes[1].trim());

			if (!esPosicionValida(sala, fila, columna)) {

				System.out.println("Error: La fila o columna están fuera de rango.");
			} else if (reservarAsiento(sala, fila, columna)) {

				System.out.println("¡Asiento reservado con éxito!");
			} else {

				System.out.println(
						"Error: El asiento no está libre (estado actual del asiento: " + sala[fila][columna] + ")");
			}
		} catch (Exception e) {

			System.out.println("Error: Formato incorrecto. Debes usar números separados por una coma.");
		}
	}

	// Función que maneja la lógica de pedir datos y llamar a reservarGrupoEnFila
	static void gestionarReservaGrupo(Scanner reader, char[][] sala) {

		// Variabele que representa la fila
		int fila = leerEnteroSeguro(reader, "Introduce la fila:");

		// Variable que cuenta el número de personas
		int numPersonas = leerEnteroSeguro(reader, "Introduce el número de personas: ");

		int[] resultado = reservarGrupoEnFila(sala, fila, numPersonas);

		// Si todo está correcto
		if (resultado != null) {
			System.out.println("¡Reserva completada! Grupo asignado en la fila " + fila + " desde la columna "
					+ resultado[0] + " hasta " + resultado[1] + ".");
		} else {
			// Informar si no hay hueco o los rangos son malos
			System.out.println(
					"Error: No hay suficiente espacio consecutivo en esa fila o los datos introducidos no son válidos.");
		}
	}

	// Función para evitar que el programa se rompa al pedir un entero
	static int leerEnteroSeguro(Scanner reader, String mensaje) {
		while (true) {

			System.out.print(mensaje);
			try {
				return Integer.parseInt(reader.nextLine().trim());
			} catch (NumberFormatException e) {

				System.out.println("Error: Debes introducir un número entero válido.");
			}
		}
	}
}
