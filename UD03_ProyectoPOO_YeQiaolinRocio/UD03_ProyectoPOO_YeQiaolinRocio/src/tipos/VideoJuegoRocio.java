package tipos;

import java.util.Objects;

public class VideoJuegoRocio {
	
	// E1 Define, como mínimo, cuatro atributos privados con significado real 
	// en tu temática. Debe existir: un identificador único (por ejemplo, 
	// código o matrícula), un nombre o descripción, un dato numérico útil 
	// para realizar cálculos, y un cuarto dato de tu elección (por ejemplo, 
	// categoría, estado, fecha o atributo booleano).
	
	private final Integer ID;
	private String nombre; 
	private Double precio;
	private final String FECHA_DE_SALIDA;
	private Integer horasJugadas;
	private Boolean completado;
	private Genero genero;
	
	// E2:  El identificador se establece en el constructor y no puede 
	// cambiarse después: emplea private final y un getter, sin setter. 
	// Diseña un constructor por parámetros que inicialice correctamente 
	// todos los datos necesarios.
	
	// E3:  Incluye getters y solo los setters razonables. Valida tanto al 
	// construir como al modificar (por ejemplo, texto no vacío, cantidades 
	// no negativas o fechas coherentes). Usa IllegalArgumentException cuando 
	// corresponda.

	public VideoJuegoRocio(Integer id, String nombre, Double precio, String fechaDeSalida, Integer horasJugadas,
			Boolean completado, Genero genero) {
		this.ID = id;
		this.nombre = nombre;
		this.precio = precio;
		this.FECHA_DE_SALIDA = fechaDeSalida;
		this.horasJugadas = horasJugadas;
		this.completado = completado;
		this.genero = genero;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Integer getHorasJugadas() {
		return horasJugadas;
	}

	public void setHorasJugadas(Integer horasJugadas) {
		this.horasJugadas = horasJugadas;
	}

	public Boolean getCompletado() {
		return completado;
	}

	public void setCompletado(Boolean completado) {
		this.completado = completado;
	}

	public Integer getID() {
		return ID;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public String getFECHA_DE_SALIDA() {
		return FECHA_DE_SALIDA;
	}

	public Genero getGenero() {
		return genero;
	}
	
	// E5: Añade al menos un método de consulta o propiedad calculada que NO
	// se guarde como atributo (por ejemplo, antigüedad, precio con IVA, 
	// puntuación media o valor calculado).
	
    public String calcularCategoriaDedicacion() {
        if (horasJugadas == 0) {
            return "Sin empezar";
        } else if (horasJugadas < 20) {
            return "NOOB";
        } else if (horasJugadas < 80) {
            return "CASUAL";
        } else {
            return "PRO";
        }
    }
    
	// E6: Sobrescribe toString() con una representación breve y útil de la 
    // entidad.
	@Override
	public String toString() {
		return "ID=" + ID + ", Nombre = " + nombre + ", Precio = " + precio + ", Fecha de Salida = "
				+ FECHA_DE_SALIDA + ", Horas Jugadas = " + horasJugadas + ", ¿Completado? = " + completado + ", Genero = " + genero;
	}

	// EXTRA
	@Override
	public int hashCode() {
		return Objects.hash(ID);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		VideoJuegoRocio other = (VideoJuegoRocio) obj;
		return Objects.equals(ID, other.ID);
	}
	
}
