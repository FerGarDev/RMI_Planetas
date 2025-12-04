package Explorador;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

// Se declara la clase plneta con un mapa y atributos, con su constructor
public class Planeta {
	private String nombre;
	private String tipo;
	private String distanciaTierra;
	private Map<String, Integer> recursos;

	public Planeta(String nombre, String tipo, String distanciaTierra) {
		this.nombre = nombre;
		this.tipo = tipo;
		this.distanciaTierra = distanciaTierra;
		this.recursos = new HashMap<String, Integer>();
	}

	// getters y setters
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getDistanciaTierra() {
		return distanciaTierra;
	}

	public void setDistanciaTierra(String distanciaTierra) {
		this.distanciaTierra = distanciaTierra;
	}

	// Los recursos se añadiran a un Stringbuilder que ira recogiendo cada uno, para
	// luego volverlo string y devolver todo
	public String getRecursos() {
		StringBuilder recursosTexto = new StringBuilder();
		ArrayList<String> keys = new ArrayList<>(recursos.keySet());
		for (int i = 0; i < recursos.size(); i++) {
			if (i == recursos.size() - 1) {
				recursosTexto.append(keys.get(i) + " (" + recursos.get(keys.get(i)) + ")");
			} else {
				recursosTexto.append(keys.get(i) + " (" + recursos.get(keys.get(i)) + ") ");
			}
		}
		String devolver = recursosTexto.toString();
		return devolver;
	}

	public void setRecursos(Map<String, Integer> recursos) {
		this.recursos = recursos;
	}

	// Para añadir los recursos se usa un put, con otra lista se comprueba si ya
	// estaba para devolver que se actulizo el dato y no se anhiadio
	public boolean anhiadirRecurso(String recurso, int cantidad) {
		ArrayList<String> keys = new ArrayList<>(recursos.keySet());
		if (keys.contains(recurso)) {
			recursos.put(recurso, cantidad);
			return true;
		} else {
			recursos.put(recurso, cantidad);
			return false;
		}
	}

}
