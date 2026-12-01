package model;

/**
 * Clase Base de Servicio Turistico
 */
public class ServicioTuristico {
    private String nombre;
    private Double duracionHoras;

    /**
     * Constructor Vacio
     */
    public ServicioTuristico() {
    }

    /**
     * Constructor de Copia
     * @param servicioTuristico
     */
    public ServicioTuristico(ServicioTuristico servicioTuristico) {
        this.nombre = servicioTuristico.nombre;
        this.duracionHoras = servicioTuristico.duracionHoras;
    }

    /**
     * Constructor Completo
     * @param nombre
     * @param duracionHoras
     */
    public ServicioTuristico(String nombre, Double duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    public void mostrarInformacion(int indentacion = 0) {
        String tabs = "";
        for (int i = 0; i < indentacion; i++) { tabs += "\t"; }

        System.out.println(tabs + "Nombre: " + getNombre());
        System.out.println(tabs + "Duracion Horas: " + getDuracionHoras());
    }

    /**
     * Getter de Nombre
     * @return
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Setter de Nombre
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Getter de Duracion en Horas
     * @return
     */
    public Double getDuracionHoras() {
        return duracionHoras;
    }

    /**
     * Setter de Duracion en Horas
     * @param duracionHoras
     */
    public void setDuracionHoras(Double duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    @Override
    public String toString() {
        return "ServicioTuristico{" +
                "nombre='" + nombre + '\'' +
                ", duracionHoras=" + duracionHoras +
                '}';
    }
}
