package modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

// maneja la coleccion de cantantes con ArrayList y HashMap
public class GestionCantantes {

    // lista para iterar, ordenar y aplicar busqueda binaria
    private ArrayList<CantanteFamoso> listaCantantes;

    // mapa para buscar y modificar por nombre en O(1)
    private HashMap<String, CantanteFamoso> mapaCantantes;

    public GestionCantantes() {
        listaCantantes = new ArrayList<>();
        mapaCantantes = new HashMap<>();

        // dos cantantes de ejemplo que pide la guia
        agregarCantante(new CantanteFamoso("Michael Jackson", "Thriller", 66000000));
        agregarCantante(new CantanteFamoso("Un Corazon", "Kintsugi", 31000000));
    }

    // agrega el cantante a la lista y al mapa
    public void agregarCantante(CantanteFamoso c) {
        listaCantantes.add(c);
        mapaCantantes.put(c.getNombre(), c);
    }

    // elimina por nombre usando el mapa para encontrarlo rapido — punto F
    public boolean eliminarCantante(String nombre) {
        CantanteFamoso c = mapaCantantes.remove(nombre);
        if (c != null) {
            listaCantantes.remove(c);
            return true;
        }
        return false;
    }

    // modifica los datos del cantante — punto G
    // si cambia el nombre, actualiza tambien la clave del HashMap
    public boolean modificarCantante(String nombreActual, String nuevoNombre,
                                     String nuevoDisco, int nuevasVentas) {
        CantanteFamoso c = mapaCantantes.get(nombreActual);
        if (c == null) return false;

        if (!nombreActual.equals(nuevoNombre)) {
            mapaCantantes.remove(nombreActual);
            c.setNombre(nuevoNombre);
            mapaCantantes.put(nuevoNombre, c);
        }
        c.setDiscoConMasVentas(nuevoDisco);
        c.setTotalDeVentas(nuevasVentas);
        return true;
    }

    // devuelve copia de la lista ordenada de mayor a menor ventas — punto H
    public ArrayList<CantanteFamoso> obtenerListaMayorAMenor() {
        ArrayList<CantanteFamoso> copia = new ArrayList<>(listaCantantes);
        copia.sort((a, b) -> b.getTotalDeVentas() - a.getTotalDeVentas());
        return copia;
    }

    // devuelve copia de la lista ordenada de menor a mayor ventas — punto I
    public ArrayList<CantanteFamoso> obtenerListaMenorAMayor() {
        ArrayList<CantanteFamoso> copia = new ArrayList<>(listaCantantes);
        copia.sort((a, b) -> a.getTotalDeVentas() - b.getTotalDeVentas());
        return copia;
    }

    // busqueda binaria sobre la lista ordenada por ventas
    // retorna todos los cantantes que coincidan con ese total
    public List<CantanteFamoso> busquedaBinariaPorVentas(int ventas) {
        ArrayList<CantanteFamoso> ordenada = obtenerListaMenorAMayor();
        List<CantanteFamoso> resultado = new ArrayList<>();

        int inicio = 0;
        int fin = ordenada.size() - 1;
        int posicionEncontrada = -1;

        // busqueda binaria clasica
        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            int ventasMedio = ordenada.get(medio).getTotalDeVentas();

            if (ventasMedio == ventas) {
                posicionEncontrada = medio;
                break;
            } else if (ventasMedio < ventas) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        if (posicionEncontrada == -1) return resultado;

        // expandimos hacia ambos lados por si hay varios con el mismo total
        int i = posicionEncontrada;
        while (i >= 0 && ordenada.get(i).getTotalDeVentas() == ventas) {
            resultado.add(0, ordenada.get(i));
            i--;
        }
        i = posicionEncontrada + 1;
        while (i < ordenada.size() && ordenada.get(i).getTotalDeVentas() == ventas) {
            resultado.add(ordenada.get(i));
            i++;
        }

        return resultado;
    }

    // iterador sobre la lista en orden de insercion
    public Iterator<CantanteFamoso> obtenerIterador() {
        return listaCantantes.iterator();
    }

    public ArrayList<CantanteFamoso> getListaCantantes() {
        return listaCantantes;
    }
}