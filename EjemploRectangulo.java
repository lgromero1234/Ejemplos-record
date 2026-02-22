
// Record Rectangulo: representa un rectángulo con base y altura
public record Rectangulo(double base, double altura) { // Declaramos el record
    
    public double calcularArea() { // Método adicional para calcular el área
        return base * altura; // Retornamos la multiplicación de base por altura
    } // Fin del método
    
} // Fin del record

// Clase principal para probar el record Rectangulo
class EjemploRectangulo { // Declaramos la clase principal
    
    public static void main(String[] args) { // Método principal
        
        Rectangulo r = new Rectangulo(5, 3); // Creamos un rectángulo
        
        System.out.println(r.base()); // Mostramos la base
        System.out.println(r.altura()); // Mostramos la altura
        
        System.out.println("Área: " + r.calcularArea()); // Mostramos el área calculada
        
    } // Fin del main
    
} // Fin de la clase
