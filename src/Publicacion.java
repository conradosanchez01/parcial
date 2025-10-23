public class Publicacion {

private String codigo;
private String titulo;
private int aniopublicacion;

public Publicacion( String codigo, String titulo, int aniopublicacion)
{
    this.codigo=codigo;
    this.titulo=titulo;
    this.aniopublicacion=aniopublicacion;

}

public int getAniopublicacion() {
    return aniopublicacion;
}
public String getCodigo() {
    return codigo;
}
public String getTitulo() {
    return titulo;
}

public void setAniopublicacion(int aniopublicacion) {
    this.aniopublicacion = aniopublicacion;
}
public void setCodigo(String codigo) {
    this.codigo = codigo;
}
public void setTitulo(String titulo) {
    this.titulo = titulo;
}

public String mostrarDatos()
{
    return "Publicacion:"+codigo+"--Titulo:"+ titulo + "--Año:"+aniopublicacion;
}




}