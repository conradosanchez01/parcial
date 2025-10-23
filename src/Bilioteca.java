public class Bilioteca {
    


  // → ordena de más reciente a más antiguo
  public void ordenarPorAnio(Publicacion[] lista)
    {
        for (int i = 0; i < lista.length - 1; i++) {
                for (int j = 0; j < lista.length - i - 1; j++) {
          if (lista[j].getAniopublicacion() < lista[j + 1].getAniopublicacion()) {
         Publicacion temp = lista[j];
             lista[j] = lista[j + 1];
        lista[j + 1] = temp;
                }
            }
        }
    } 



    public Publicacion buscarPorTitulo(Publicacion[] lista, String titulo) 
    {
        for (Publicacion pub : lista) {
         if (pub.getTitulo().equalsIgnoreCase(titulo)) {
          return pub;
         }
        }
        return null;
    }
}


