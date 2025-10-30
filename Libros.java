public class Libros
    extends Publicacion
    implements Prestamo
{
    private String autor;
    
    public Libros(String titulo, int añoPublicacion, String autor)
    {
        super(titulo, añoPublicacion);
        this.autor = autor;
    }

    @Override
    public String mostrarDatos()
    {
        return "Libro: " + this.getTitulo() + "- Autor:" + this.autor + "- Año: " + this.getAñoPublicacion();
    }

    @Override
    public String tipoPrestamo()
    {
        return "Prestamo por 15 dias";
    }
}
