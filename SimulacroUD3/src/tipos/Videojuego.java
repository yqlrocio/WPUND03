package tipos;

import java.util.Objects;

public class Videojuego {

	// EJERCICIO 1
	
	// Una ludoteca necesita gestionar sus videojuegos. Crea la clase 
	// Videojuego en el paquete tipos. Cada videojuego tiene los siguientes 
	// atributos privados: String codigo, String titulo, Integer 
	// minutosJugados y Boolean completado. El código identifica de forma 
	// única al videojuego y no puede modificarse después de crearlo.
	
	private final String codigo; 
	private String titulo; 
	private Integer minutosJugados; 
	private Boolean completado;
	
	// a) Declara los atributos, un constructor que reciba los cuatro valores 
	// y un segundo constructor que reciba solamente código y título. En el 
	// segundo, inicia los minutos a 0 y completado a false. Utiliza this para 
	// llamar al primer constructor. 
	public Videojuego(String codigo, String titulo, Integer minutosJugados, Boolean completado) {
		this.codigo = codigo;
		this.titulo = titulo;
		this.minutosJugados = minutosJugados;
		this.completado = completado;
	}

	public Videojuego(String codigo, String titulo) {
		this(codigo, titulo, 0, false);
	}

	// b) Implementa los getters de los cuatro atributos y un setter 
	// únicamente para titulo. Puedes suponer que los códigos y títulos son 
	// cadenas no vacías ni null y que los demás valores iniciales son 
	// válidos. 
	
	public String getCodigo() {
		return codigo;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Integer getMinutosJugados() {
		return minutosJugados;
	}

	public Boolean getCompletado() {
		return completado;
	}

	// c) Implementa jugar: aumenta minutosJugados solo cuando minutos sea 
	// positivo y el videojuego no esté completado. En cualquier otro caso, 
	// no modifica el objeto. Implementa también completar(), que cambia 
	// completado a true, y getHorasJugadas(), que devuelve las horas 
	// jugadas como Double (por ejemplo, 90 minutos → 1.5). No almacenes 
	// las horas en otro atributo.
	
	public void jugar (Integer minutos) {
		if (minutos > 0 && completado == false) {
			minutosJugados += minutos;
		}
	}
	
	public void completar () {
		completado = true; 
	}
	
	public Double getHorasJugadas() {
		return minutosJugados/60.0; 
	}

	// d) Sobrescribe toString() mostrando los cuatro atributos. 
	// Sobrescribe equals(Object obj) y hashCode() para que dos 
	// videojuegos sean iguales cuando tengan el mismo código, aunque sus 
	// títulos o minutos sean distintos.
	
	@Override
	public String toString() {
		return "Videojuego [codigo=" + codigo + ", titulo=" + titulo + ", minutosJugados=" + minutosJugados
				+ ", completado=" + completado + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(codigo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Videojuego other = (Videojuego) obj;
		return Objects.equals(codigo, other.codigo);
	}
	
}