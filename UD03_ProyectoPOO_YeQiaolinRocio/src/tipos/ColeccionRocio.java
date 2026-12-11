package tipos;

import java.util.ArrayList;
import java.util.List;

public class ColeccionRocio {
	
	// C1:  La clase contenedora tiene al menos dos atributos: un dato que la 
	// identifique (por ejemplo, nombre del taller) y una lista privada 
	// List<Entidad> de la clase anterior. Inicializa la lista correctamente.

	public String jugador;
	private List <VideoJuegoRocio> juegos;
	
	public ColeccionRocio(String jugador) {
	    if (jugador == null || jugador.isBlank()) {
	        throw new IllegalArgumentException("El nombre del jugador no puede estar vacío");
	    }
	    this.jugador = jugador;
	    this.juegos = new ArrayList<>();
	}	
	
	// C2: Implementa agregar(Entidad elemento). No debe admitirse null ni 
	// otro elemento con el mismo identificador. Indica el éxito de la 
	// operación mediante boolean o documenta claramente el uso de excepciones.

	public boolean agregar(VideoJuegoRocio juego) {
	    if (juego == null) {
	        return false;
	    }
	    for (VideoJuegoRocio j : this.juegos) {
	        if (j.getID().equals(juego.getID())) { 
	            return false;
	        }
	    }
	    return this.juegos.add(juego);
	}
	
	public String getJugador() {
		return jugador;
	}

	public void setJugador(String jugador) {
		this.jugador = jugador;
	}

	public List<VideoJuegoRocio> getJuegos() {
		return new ArrayList<>(juegos);
	}

	// C3: Implementa buscarPorId(String id), que devuelva la entidad 
	// localizada o null si no aparece. Para códigos String utiliza equals(), 
	// nunca ==.
	
	public VideoJuegoRocio buscarPorId(Integer id) {
	    if (id == null) {
	        return null;
	    }
	    for (VideoJuegoRocio juego : this.juegos) {
	        if (juego.getID().equals(id)) {
	            return juego;
	        }
	    }

	    return null;
	}
		
	// C4: Implementa eliminarPorId(String id), que retire el objeto si 
	// existe y permita comprobar si se ha eliminado.
	
	public boolean eliminarPorId(Integer id) {
	    if (id == null) {
	        return false;
	    }

	    for (VideoJuegoRocio juego : this.juegos) {
	        if (juego.getID().equals(id)) {
	            this.juegos.remove(juego);
	            return true;
	        }
	    }
	    
	    return false;
	}
	
	// C5: Implementa contarElementos() y un mecanismo legible para mostrar 
	// el contenido completo (por ejemplo, toString() con un recorrido de la 
	// lista).
    public int contarElementos() {
        return juegos.size();
    }
    
	// C8: Implementa calcularMedia...(): calcula la media del mismo atributo 
    // numérico y devuelve 0.0 cuando no haya elementos. Recorre la lista 
    // con for o for-each.

	public Integer calcularMediaHoras() {
		Integer suma = 0;
		Integer contador = 0;
		
		for (VideoJuegoRocio juego : juegos) {
			Integer horaJuegoActual = juego.getHorasJugadas();
			suma += horaJuegoActual;
			contador++;
		}
		
		return suma/contador;
	}

	// MÉTODOS EQUIVALENTES A LOS MÉTODOS DEL EXAMEN TEMA 2
	
	// Sirve para buscar el primer juego que encaje con un género y un presupuesto máximo:
	public VideoJuegoRocio primeroBaratoPorGenero(Genero genero, double precioMaximo) {
		VideoJuegoRocio res = null;
		for (VideoJuegoRocio juego : juegos) {
			if (juego.getGenero() == genero && juego.getPrecio() <= precioMaximo) {
				res = juego;
				break;
			}
		}
		return res;
	}
}
