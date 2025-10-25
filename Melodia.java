public class Melodia {
    private String nombre;
    private String genero;
    private String compositor;
    private int y_lanzamiento;
    private String cantante;
    private float precio;
    private String formato;


    public Melodia(String nombre, String genero, String compositor, int y_lanzamiento, float precio, String formato, String cantante) {
        this.nombre = nombre;
        this.genero = genero;
        this.compositor = compositor;
        this.y_lanzamiento = y_lanzamiento;
        this.precio = precio;
        this.formato = formato;
        this.cantante = cantante;

    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getGenero() {
        return genero;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    }
    public String getCompositor() {
        return compositor;
    }
    public void setCompositor(String compositor) {
        this.compositor = compositor;
    }
    public int getY_lanzamiento() {
        return y_lanzamiento;

    }
    public void setY_lanzamiento(int y_lanzamiento) {
        this.y_lanzamiento = y_lanzamiento;
    }
    public float getPrecio() {
        return precio;
    }
    public void setPrecio(float precio) {
        this.precio = precio;
    }
    public String getFormato() {
        return formato;
    }
    public void setFormato(String formato) {
        this.formato = formato;
    }
    public String getCantante() {
        return cantante;
    }
    public void setCantante(String cantante) {
        this.cantante = cantante;
    }

    public String toString(){
        return "Nombre: "+nombre + ", Genero:" + genero+", Compositor: "+compositor+", Año: "+y_lanzamiento+", Cantante: "+ cantante+", Precio: "+precio+", Formato: "+formato;
    }

}
