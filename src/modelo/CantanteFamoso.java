package modelo;

// representa a un cantante famoso con su disco mas vendido
public class CantanteFamoso {

    private String nombre;
    private String discoConMasVentas;
    private int totalDeVentas;

    public CantanteFamoso(String nombre, String discoConMasVentas, int totalDeVentas) {
        this.nombre = nombre;
        this.discoConMasVentas = discoConMasVentas;
        this.totalDeVentas = totalDeVentas;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDiscoConMasVentas() { return discoConMasVentas; }
    public void setDiscoConMasVentas(String discoConMasVentas) { this.discoConMasVentas = discoConMasVentas; }

    public int getTotalDeVentas() { return totalDeVentas; }
    public void setTotalDeVentas(int totalDeVentas) { this.totalDeVentas = totalDeVentas; }

    @Override
    public String toString() {
        return nombre + " | " + discoConMasVentas + " | " + totalDeVentas;
    }
}