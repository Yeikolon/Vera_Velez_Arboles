package estructura;

public class Estructura {
    private int codigo;
    private String fruta;
    private Estructura izquierda;
    private Estructura derecha;
    
    public Estructura(int codigo, String fruta) {
        this.codigo = codigo;
        this.fruta = fruta;
        this.izquierda = null;
        this.derecha = null;
    }
    
    
    public int getCodigo() {
        return codigo;
    }
    
    public String getFruta() {
        return fruta;
    }
    
    public Estructura getIzquierda() {
        return izquierda;
    }
    
    public void setIzquierda(Estructura izquierda) {
        this.izquierda = izquierda;
    }
    
    public Estructura getDerecha() {
        return derecha;
    }
    
    public void setDerecha(Estructura derecha) {
        this.derecha = derecha;
    }
    
    public void mostrar() {
        System.out.print(fruta + " ");
    }
}