package test;

import modelo.Coche;
import modelo.Taller;

public class Main {

	public static void main(String[] args) {
		
		Taller taller = new Taller("Taller Nervión");
        Coche a = new Coche("1234ABC", "Seat Ibiza", 90000, 120);
        Coche b = new Coche("2345BCD", "Renault Clio", 40000, 80);
        Coche c = new Coche("3456CDE", "Dacia Duster", 150000, 300);
        taller.agregarCoche(a);
        taller.agregarCoche(b);
        taller.agregarCoche(c);
        Coche repetido = new Coche("1234abc", "Otro modelo");

        System.out.println(a == repetido); // false
        System.out.println(a.equals(repetido)); // true
        System.out.println(taller.agregarCoche(repetido)); // false
        System.out.println(taller.getNumeroCoches()); // 3
        System.out.println(taller.getCosteTotal()); // 500.0
        System.out.println(taller.getCosteMedio());
        System.out.println(taller.getCocheMasCaro());
        System.out.println(taller.buscarCoche("2345bcd"));
        System.out.println(taller.esCosteCasiCreciente()); // true
        System.out.println(taller);
        
        // MÉTODOS RELACIONADOS CON LOS EJERCICIOS DE LA UND02
        System.out.println("----- MÉTODOS RELACIONADO CON LA UND02 -----");
        
     // 1. Instanciar el gestor y añadir coches de prueba
     Coche d = new Coche("1111AAA", "Seat Ibiza", 50000, 100.0);   // NORMAL
     Coche e = new Coche("2222BBB", "Renault Clio", 120000, 250.0);  // REVISIÓN
     Coche f = new Coche("3333CCC", "Dacia Duster", 210000, 150.0);  // URGENTE (por km)
     Coche g = new Coche("4444DDD", "Dacia Duster", 40000, 600.0);   // URGENTE (por coste)
     Coche h = new Coche("5555EEE", "Seat Ibiza", 14800, 80.0);    // A 200 km de revisión de 15.000
     taller.agregarCoche(d);
     taller.agregarCoche(e);
     taller.agregarCoche(f);
     taller.agregarCoche(g);
     taller.agregarCoche(h);
     
     // --- TEST TODO 1: clasificarMantenimiento ---
     System.out.println("=== TEST 1: Clasificar Mantenimiento ===");
     System.out.println("1111AAA (Esperado: NORMAL): " + taller.clasificarMantenimiento("1111AAA"));
     System.out.println("2222BBB (Esperado: REVISIÓN): " + taller.clasificarMantenimiento("2222BBB"));
     System.out.println("3333CCC (Esperado: URGENTE): " + taller.clasificarMantenimiento("3333CCC"));
     System.out.println("4444DDD (Esperado: URGENTE): " + taller.clasificarMantenimiento("4444DDD"));
     System.out.println("9999ZZZ (Esperado: NO_ENCONTRADO): " + taller.clasificarMantenimiento("9999ZZZ"));

     // --- TEST TODO 2: imprimirGraficoCostes ---
     System.out.println("\n=== TEST 2: Gráfico de Costes (100€ por *) ===");
     taller.imprimirGraficoCostes(100);
     // Esperado: 1111AAA (*), 2222BBB (**), 3333CCC (*), 4444DDD (******), 5555EEE (sin asteriscos)

     // --- TEST TODO 3: primeroPendienteRevision ---
     System.out.println("\n=== TEST 3: Primero Pendiente Revisión ===");
     // Intervalo cada 15.000 km, margen de 500 km.
     // 50000 % 15000 = 5000 (faltan 10000) -> No
     // 120000 % 15000 = 0 (en tu versión examen faltan 15000, en la comentada faltan 0)
     // 14800 % 15000 = 14800 (faltan 200 <= 500) -> Sí (5555EEE)
     Coche pendiente = taller.primeroPendienteRevision(15000, 500);
     System.out.println("Coche encontrado: " + (pendiente != null ? pendiente.getMatricula() : "Ninguno"));

     // --- TEST TODO 4: getCosteTotalRecursivo ---
     System.out.println("\n=== TEST 4: Coste Total Recursivo ===");
     // Suma esperada: 100 + 250 + 150 + 600 + 80 = 1180.0
     System.out.println("Coste total (Esperado: 1180.0): " + taller.getCosteTotalRecursivo());

     // --- TEST TODO 5: primeraVentanaObjetivo ---
     System.out.println("\n=== TEST 5: Primera Ventana Objetivo ===");
     // Buscamos 2 coches seguidos cuya suma sea >= 750.0
     // Índices 2 y 3 (150.0 + 600.0 = 750.0) -> Esperado: índice 2
     System.out.println("Índice ventana (Esperado: 2): " + taller.primeraVentanaObjetivo(2, 750.0));
     System.out.println("Índice ventana imposible (Esperado: -1): " + taller.primeraVentanaObjetivo(2, 5000.0));

     // --- TEST TODO 6: alternatesRepairCost ---
     System.out.println("\n=== TEST 6: Alternancia de Costes ===");
     // Con umbral 200.0, los costes son: [100(B), 250(A), 150(B), 600(A), 80(B)] -> Alternan perfectamente (true)
     System.out.println("Alterna con umbral 200 (Esperado: true): " + taller.alternatesRepairCost(200.0));
     // Con umbral 500.0, los costes son: [100(B), 250(B)...] -> Dos bajos seguidos (false)
     System.out.println("Alterna con umbral 500 (Esperado: false): " + taller.alternatesRepairCost(500.0));
    }
}

