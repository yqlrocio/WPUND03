package test;

import java.util.ArrayList;
import java.util.List;
import ejercicios.Ejercicios1;
import utiles.Utiles1;

public class TestEjercicios1 {

    public static void main(String[] args) {
        //List<Integer> numeros = List.of(2, 4, 3, 6, 5, 28);
    	List<Integer> numeros = new ArrayList<Integer>();
    	numeros.add(2);numeros.add(4);numeros.add(3);
    	numeros.add(6);numeros.add(5);numeros.add(28);
        System.out.println("Lista: " + numeros);
        
        List<String> lista = List.of("dulce", "ácido", "dulce", "misterioso"); // null peta

        List<Integer> recorrido = List.of(2, 3, 4, -1, 5);
        
        List<Integer> magia = List.of(3, 9, 7, 4, 10);
        
        List<Integer> num = List.of(3, 9, 0, 4, 10, 0, -3, 5); 
        
        System.out.println("\n--- SUMAS ---");
        System.out.println("Suma 1 (for-each): " + Ejercicios1.suma1(numeros));
        System.out.println("Suma 2 (for):      " + Ejercicios1.suma2(numeros));
        System.out.println("Suma 3 (while):    " + Ejercicios1.suma3(numeros));

        System.out.println("\n--- CONTADORES ---");
        System.out.println("Cantidad de pares:     " + Ejercicios1.contarPares(numeros));
        System.out.println("Cantidad de primos:    " + Ejercicios1.contarPrimos(numeros));
        System.out.println("Cantidad de perfectos: " + Ejercicios1.contarPerfectos(numeros));

        System.out.println("\n--- MEDIAS ---");
        System.out.println("Media 1 (for-each): " + Ejercicios1.media1(numeros));
        System.out.println("Media 2 (for):      " + Ejercicios1.media2(numeros));
        System.out.println("Media 3 (while):    " + Ejercicios1.media3(numeros));

        System.out.println("\n--- PRUEBAS DE UTILES ---");
        System.out.println("¿7 es primo?       " + Utiles1.esPrimo(7));
        System.out.println("¿9 es primo?       " + Utiles1.esPrimo(9));
        System.out.println("¿6 es perfecto?    " + Utiles1.esPerfecto(6));
        System.out.println("¿28 es perfecto?   " + Utiles1.esPerfecto(28));
        System.out.println("¿12 es perfecto?   " + Utiles1.esPerfecto(12));
        
        //TODO Seguir haciendo las pruebas de los ejercicios
        System.out.println("\n--- FACTORIAL DE UN NÚMERO ---");
        System.out.println("El factorial de 5 es -->       " + Utiles1.esPrimo(5));
        System.out.println("El factorial de 7 es -->       " + Utiles1.esPrimo(7));
        
        
        //----------EJERCICIOS DE LA PRUEBA----------
    
        System.out.println("\n--- CONTROL DE ACCESO AL BAILE DE LOS MONSTRUOS ---");
        System.out.println(Ejercicios1.puedeEntrar(16, true, "zombie"));   // true 
        System.out.println(Ejercicios1.puedeEntrar(15, false, "vampiro")); // true 
        System.out.println(Ejercicios1.puedeEntrar(15, false, "bruja"));   //false 
    
        System.out.println("\n--- CLASIFICADOR DE CARAMELOS ---");
        System.out.println(Ejercicios1.cuentaCaramelos(lista, "dulce"));
        
        System.out.println("\n--- CONTADOR DE PASOS EN EL LABERINTO ---");
        System.out.println(Ejercicios1.pasosLaberinto(recorrido)); // 9 
        
        System.out.println("\n--- NIVEL MEDIO DE MAGIA EN LAS CALABAZAS ---");
        System.out.println(Ejercicios1.promedioMagia(magia)); // 8.67
        
        System.out.println("\n--- RECURSIVIDAD: CUENTA ATRÁS DE SUSTOS ---");
        Ejercicios1.cuentaAtrasSustos(4); 
        
        System.out.println("\n--- LA SUMA ENTRE LOS DOS CEROS ---");
        System.out.println(Ejercicios1.sumaEntreCeros(num)); // 4+10=14
        
    }
}
