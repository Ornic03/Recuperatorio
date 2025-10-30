public class Main 
{
    public static void main(String[] args) 
    {
        Biblioteca b = new Biblioteca("Biblioteca Central", 10);

        b.agregarPublicacion(new Libros("El Quijote", 1605, "Cervantes"));
        b.agregarPublicacion(new Libros("1984", 1949, "George Orwell"));
        b.agregarPublicacion(new Revista("National Geographic", 2023, 101));
        b.agregarPublicacion(new Revista("Science Today", 2022, 58));

        System.out.println("Catálogo original:");
        b.mostrarCatalogo();

        b.ordenarPorAñoDesc();
        System.out.println("Catálogo ordenado (más recientes primero):");
        b.mostrarCatalogo();

        String tituloBuscado = "1984";
        Publicacion encontrada = b.buscarPorTitulo(tituloBuscado);
        System.out.println("Búsqueda de: " + tituloBuscado );

        if (encontrada != null)
        {
            System.out.println(encontrada.mostrarDatos());
        }
        else
        {
            System.out.println("No se encontró el título.");
        }
            
        // Interfaz IGestionPrestamos
        IGestionPrestamos usuario = new Usuario("Ana Pérez", 3);

        usuario.agregarPrestamo(encontrada);
        usuario.agregarPrestamo(new Revista("National Geographic", 2023, 101));

        System.out.println("Préstamos del usuario:");
        usuario.mostrarPrestamos();
    }
}
