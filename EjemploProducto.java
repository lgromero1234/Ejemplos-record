
// Record Producto: representa un producto con nombre y precio
public record Producto(String nombre, double precio) { // Declaramos el record
    
    public Producto { // Constructor compacto del record
        
        if (precio < 0) { // Validamos que el precio no sea negativo
            throw new IllegalArgumentException("El precio no puede ser negativo"); // Lanzamos error si es inválido
        }
        
    } // Fin del constructor
    
} // Fin del record

// Clase principal para probar el record Producto
class EjemploProducto { // Declaramos la clase principal
    
    public static void main(String[] args) { // Método principal
        
        Producto p = new Producto("Laptop", 2500.0); // Creamos un producto válido
        
        System.out.println(p.nombre()); // Mostramos el nombre
        System.out.println(p.precio()); // Mostramos el precio
        
        System.out.println(p); // Mostramos el objeto completo
        
    } // Fin del main
    
} // Fin de la clase
