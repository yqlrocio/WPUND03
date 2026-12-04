package test;

import tipos.ColeccionRocio;
import tipos.Genero;
import tipos.VideoJuegoRocio;

public class TestProyecto {

	public static void main(String[] args) {
		
		// P1: Crea una contenedora y al menos seis objetos entidad con 
		// valores diferentes. Debe haber varios elementos de alguna categoría 
		// o estado para que el filtrado tenga sentido.
		
		ColeccionRocio miColeccion = new ColeccionRocio ("Rocio");

		VideoJuegoRocio v1 = new VideoJuegoRocio(1, "Elden Ring", 59.00, "18/07/2019", 23, false, Genero.RPG);
		VideoJuegoRocio v2 = new VideoJuegoRocio(2, "Minecraft", 35.00, "04/02/2011", 274, true, Genero.SURVIVAL);
		VideoJuegoRocio v3 = new VideoJuegoRocio(3, "Call Of Duty", 72.50, "11/07/2016", 108, false, Genero.FPS);
		
		// P2: Agrega los seis elementos. Intenta añadir uno con un 
		// identificador repetido y otro null; demuestra que la colección 
		// conserva los datos correctos.
		
		miColeccion.agregar(v1);
		miColeccion.agregar(v2);
		miColeccion.agregar(v3);
		
		// P3: Busca un identificador existente y otro que no exista. Muestra 
		// cómo interpretas el resultado null sin provocar NullPointerException.
		
		VideoJuegoRocio videoJuegoABuscar = miColeccion.buscarPorId(3);
		
		// P4:  Elimina un elemento existente y vuelve a intentar eliminarlo; 
		// comprueba cuántos elementos quedan.

		miColeccion.eliminarPorId(2);
		
		// P6:  Muestra la entidad con mayor valor numérico, la media y tu 
		// operación específica. Repite el cálculo también con una contenedora vacía.
		
		System.out.println("La media de hora de juegos de Rocio es de: " + miColeccion.calcularMediaHoras());
		
		// EXTRA
		System.out.println("El juego que buscabas es: " + videoJuegoABuscar);
		
	}

}
