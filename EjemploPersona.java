
// Record Persona: representa una persona con nombre y edad
public record Persona(String nombre, int edad) { // Declaramos un record con dos atributos
    
    // No necesitamos escribir constructor ni getters
    // Java los genera automáticamente para los records
    
} // Fin del record

// Clase principal para probar el record Persona
class EjemploPersona { // Declaramos la clase principal
    
    public static void main(String[] args) { // Método principal del programa
        
        Persona p = new Persona("Ana", 19); // Creamos un objeto Persona
        
        System.out.println(p.nombre()); // Mostramos el nombre usando el método automático
        System.out.println(p.edad());   // Mostramos la edad usando el método automático
        
        System.out.println(p); // Mostramos el objeto completo usando toString()
        
    } // Fin del método main
    
} // Fin de la clase
