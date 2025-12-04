package Explorador;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;

public class RMIServer implements RMIInterfaz {

	// Lista que almacena todos los planetas
	private ArrayList<Planeta> planetas;

	public RMIServer() {
		planetas = new ArrayList<Planeta>();
	}

	@Override
	// Para añadirlo se revisa que el planeta no este registrado, una vez que se
	// confirma se añade bien gracias al constructor de planeta
	public String registrar(String nombre, String tipo, String distancia) throws RemoteException {
		for (int i = 0; i < planetas.size(); i++) {
			if (planetas.get(i).getNombre().equals(nombre)) {
				return "Planeta ya registrado";
			}
		}
		planetas.add(new Planeta(nombre, tipo, distancia));
		return "Planeta registrado correctamente";
	}

	@Override
	// Usaremos un StringBuilder que recogera cada planeta uno a uno con al final un
	// salto de linea, siendo que si
	// no tiene recursos estos no se mencionan, se confirmara que la lista no esta
	// vacia, al final se vuelve string normal y se devuelve
	public String listar() throws RemoteException {
		StringBuilder todos = new StringBuilder();
		if (planetas.isEmpty()) {
			return "No hay planetas registrados";
		} else {
			for (int i = 0; i < planetas.size(); i++) {
				if (planetas.get(i).getRecursos().isEmpty()) {
					todos.append("- " + planetas.get(i).getNombre() + " (" + planetas.get(i).getTipo() + ", "
							+ planetas.get(i).getDistanciaTierra() + " años luz)\n");

				} else {
					todos.append("- " + planetas.get(i).getNombre() + " (" + planetas.get(i).getTipo() + ", "
							+ planetas.get(i).getTipo() + " años luz) Recursos: [" + planetas.get(i).getRecursos()
							+ "]\n");
				}
			}
			String imprimir = todos.toString();
			return imprimir;
		}
	}

	@Override
	// Para la consulta se devolvera los datos interesantes del planeta si esque
	// existe, ademas en caso de no tener recursos no se pondra ninguna mencion de
	// estos
	public String consultar(String nombre) throws RemoteException {
		for (int i = 0; i < planetas.size(); i++) {
			if (planetas.get(i).getNombre().equals(nombre)) {
				if (planetas.get(i).getRecursos().isEmpty()) {
					return planetas.get(i).getNombre() + " (" + planetas.get(i).getTipo() + ", "
							+ planetas.get(i).getDistanciaTierra() + " años luz)";

				} else {
					return planetas.get(i).getNombre() + " (" + planetas.get(i).getTipo() + ", "
							+ planetas.get(i).getTipo() + " años luz) Recursos: [" + planetas.get(i).getRecursos()
							+ "]";
				}
			}
		}
		return "No encontrado";
	}

	@Override
	// Este metodo si existe el planeta se le pondra un recurso, si devuelve true
	// signifca que el recurso ya existe y devuelve cantidad actualizada
	public String anhiadirRecurso(String nombre, String tipo, Integer cantidad) throws RemoteException {
		for (int i = 0; i < planetas.size(); i++) {
			if (planetas.get(i).getNombre().equals(nombre)) {
				if (planetas.get(i).anhiadirRecurso(tipo, cantidad)) {
					return "Cantidad actualizada";
				} else {
					return "Recurso añadido correctamente";
				}
			}
		}
		return "Planeta no encontrado";

	}

	public static void main(String[] args) {
		// Se usa una estructura RMI junto con la interfaz para poder permitir
		// conectarse al cliente
		Registry reg = null;
		try {
			System.out.println("Crea el registro de objetos, escuchando en el puerto 555");
			reg = LocateRegistry.createRegistry(5555);
		} catch (Exception e) {
			System.out.println("ERROR: No se ha podido crear el registro");
			e.printStackTrace();
		}
		System.out.println("Creando el objeto servidor");
		RMIServer serverObject = new RMIServer();
		try {
			// Se usara el nombre de Explorador
			System.out.println("Inscribiendo el objeto servidor en el registro");
			System.out.println("Se le da un nombre único: Explorador");
			reg.rebind("Explorador", (RMIInterfaz) UnicastRemoteObject.exportObject(serverObject, 0));
		} catch (Exception e) {
			System.out.println("ERROR: No se ha podido inscribir el objeto servidor.");
			e.printStackTrace();
		}
	}
}