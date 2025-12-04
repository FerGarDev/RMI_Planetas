package Explorador;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.InputMismatchException;
import java.util.Scanner;

public class RMICliente {
	public static void main(String[] args) {
		RMIInterfaz explorador = null;
		// Se usa la estructura RMI para conectar bien con el servidor
		try {
			System.out.println("Localizando el registro de objetos remitos");
			Registry registry = LocateRegistry.getRegistry("localhost", 5555);
			System.out.println("Obteniendo el stab del objeto remoto");
			explorador = (RMIInterfaz) registry.lookup("Explorador");
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (explorador != null) {
			// Usamos un bucle while para el menu
			Scanner sc = new Scanner(System.in);
			boolean seguir = true;
			int seleccion = 0;
			while (seguir) {
				try {
					System.out.println("--- Explotador Galáctico RMI ---");
					System.out.println("1. Registrar planeta");
					System.out.println("2. Listar planetas");
					System.out.println("3. Consultar planeta");
					System.out.println("4. Añadir recurso a un planeta");
					System.out.println("5. Salir");
					System.out.print("Ponga una opcion: ");
					seleccion = sc.nextInt();
					sc.nextLine();
					switch (seleccion) {
					// Se usa un switch para cada seleccion saliendo con el numero 5
					case 1:
						// Se piden los datos y se imprimen
						System.out.print("Nombre: ");
						String nombre = sc.nextLine();
						System.out.print("Tipo: ");
						String tipo = sc.nextLine();
						System.out.print("Distancia: ");
						String distancia = sc.nextLine();
						try {
							System.out.println(explorador.registrar(nombre, tipo, distancia));
							System.out.println();
						} catch (RemoteException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						break;
					case 2:
						// Se registran los datos
						System.out.println("Planetas registrados:");
						System.out.println(explorador.listar());
						System.out.println();
						break;
					case 3:
						// Se piden los datos y se imprimen
						System.out.print("Planeta: ");
						String planeta2 = sc.nextLine();
						System.out.println(explorador.consultar(planeta2));
						System.out.println();
						break;
					case 4:
						// Se piden los datos y se imprimen
						System.out.print("Planeta: ");
						String planeta = sc.nextLine();
						System.out.print("Recurso: ");
						String recurso = sc.nextLine();
						System.out.print("Cantidad: ");
						int cantidad = sc.nextInt();
						try {
							System.out.println(explorador.anhiadirRecurso(planeta, recurso, cantidad));
							System.out.println();
						} catch (RemoteException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						break;
					case 5:
						System.out.println("Hasta la proxima");
						seguir = false;
						break;
					// Usamos default para numeros no parte de las opciones
					default:
						System.out.println("Ponga un numero correcto");
						System.out.println();
						break;
					}
					// Se pone InputMismatchException para no explotar el programa con datos no
					// deseados
				} catch (InputMismatchException e) {
					System.err.println("Debes de poner un numero\n");
					sc.nextLine();
				} catch (RemoteException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

		}
	}
}
