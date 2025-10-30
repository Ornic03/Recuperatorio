public class Revista
    extends Publicacion
    implements Prestamo
{
    private int numeroEdicion;

    public Revista(String titulo, int añoPublicacion, int numeroEdicion)
    {
        super(titulo, añoPublicacion);
        this.numeroEdicion = numeroEdicion;
    }

    @Override
    public String mostrarDatos()
    {
        return "Revista: " + this.getTitulo() + "- Edicion Nº: " + this.numeroEdicion + "- Año: " + this.getAñoPublicacion();
    }

    @Override
    public String tipoPrestamo()
    {
        return "Prestamospor 7 dias";
    }
}
