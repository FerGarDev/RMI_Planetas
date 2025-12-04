package Explorador;

import java.rmi.Remote;
import java.rmi.RemoteException;

// La interfaz declara los metodos principales a usar en el servidor
public interface RMIInterfaz extends Remote {
	public String registrar(String nombre, String tipo, String distancia) throws RemoteException;

	public String listar() throws RemoteException;

	public String consultar(String nombre) throws RemoteException;

	public String anhiadirRecurso(String nombre, String tipo, Integer cantidad) throws RemoteException;
}