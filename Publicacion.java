public class Publicacion 
{
    private String titulo;
    private int añoPublicacion;

    public Publicacion(String titulo, int añoPublicacion)
    {
        this.titulo = titulo;
        this.añoPublicacion = añoPublicacion;
    }

    public String getTitulo()
    {
        return this.titulo;
    }
    public void setTitulo(String nuevoTitulo)
    {
        this.titulo = nuevoTitulo;
    }

    public int getAñoPublicacion()
    {
        return this.añoPublicacion;
    }
    public void setAñoPublicacion(int nuevoAñoPublicacion)
    {
        this.añoPublicacion = nuevoAñoPublicacion;
    }

    public String mostrarDatos()
    {
        return "Publicacion: " + this.titulo + "- Año: " + this.añoPublicacion;
    }
}
