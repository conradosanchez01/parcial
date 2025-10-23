public class Revista extends Publicacion {
    
private int numeroEdicion;


public Revista(String codigo, String titulo, int aniopublicacion,int numeroEdicion)
{ super(codigo, titulo, aniopublicacion);
    this.numeroEdicion=numeroEdicion;
}



@Override
public String mostrarDatos()
{
return "--Revista:"+ getTitulo() +"--Edicion N°:"+numeroEdicion+ "--Año:"+getAniopublicacion();
}















}
