public class Libro extends Publicacion {
    
private String autor;

public Libro(String codigo, String titulo, String aniopublicacion, String autor)
{ super(codigo, titulo, aniopublicacion);
    this.autor=autor;
}


@Override
public String mostrarDatos()
{
    return "--Libro:"+ getTitulo() +"--Autor:"+autor+ "--Año:"+getAniopublicacion();
}










}
