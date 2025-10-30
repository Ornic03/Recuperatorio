public class Biblioteca 
{
    private String nombre;
    private Publicacion[] catalogo;
    private int cantidad;

    public Biblioteca(String nombre, int tamaño) 
    {
        this.nombre = nombre;
        catalogo = new Publicacion[tamaño];
        cantidad = 0;
    }

    public void agregarPublicacion(Publicacion p) 
    { //Bug 2: Esta parte esta mal ya que si esta agregando una publicacion no se tiene que poner un -1
        /*if (cantidad < catalogo.length - 1) */

    //Corregido
        if(cantidad < catalogo.length)
        {
            catalogo[cantidad] = p;
            cantidad++;
        }
        else 
        {
            System.out.println("No hay espacio disponible");
        }
    }

    public void mostrarCatalogo() 
    {
        for (int i = 0; i < cantidad; i++) 
        {
            System.out.println(catalogo[i].mostrarDatos());
        }
    }

    public void ordenarPorAñoDesc() 
    {
        for (int i = 0; i < cantidad - 1; i++) 
        {
            for (int j = 0; j < cantidad - i - 1; j++) 
            {//Bug 3: Esta mal ya que pide que sea de menor a mayor 
                //if (catalogo[j].getAñoPublicacion() > catalogo[j + 1].getAñoPublicacion()) 

            //Corregido
                if (catalogo[j].getAñoPublicacion() < catalogo[j + 1].getAñoPublicacion()) 
                {
                    Publicacion aux = catalogo[j];
                    catalogo[j] = catalogo[j + 1];
                    catalogo[j + 1] = aux;
                }
            }
        }
    }

    public Publicacion buscarPorTitulo(String titulo) 
    {
        for (int i = 0; i < cantidad; i++) 
        {
        //Bug 1: Esta mal usar getNombre(), puede ser thi.nombre, pero lo correcto seria usar el getTitulo()

            /*if (catalogo[i].getNombre().equalsIgnoreCase(titulo)) 
            {return catalogo[i];}*/

        //Corregido
            if(catalogo[i].getTitulo().equalsIgnoreCase(titulo))
            {
                return catalogo[i];
            }
        }
        return null;
    }
}
