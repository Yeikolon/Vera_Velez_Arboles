package estructura;

public class Arbol {
    private Estructura raiz;
    
    public Arbol() {
        raiz = null;
    }
    
    public void insertar(int codigo, String fruta) {
        Estructura nuevo = new Estructura(codigo, fruta);
        
        if (raiz == null) {
            raiz = nuevo;
            return;
        }
        
        Estructura actual = raiz;
        Estructura padre = null;
        
        while (actual != null) {
            padre = actual;
            
            if (codigo < actual.getCodigo()) {
                actual = actual.getIzquierda();
            } else {
                actual = actual.getDerecha();
            }
        }
        
        if (codigo < padre.getCodigo()) {
            padre.setIzquierda(nuevo);
        } else {
            padre.setDerecha(nuevo);
        }
    }
    
    public void recorrerPreorden() {
        System.out.print("PREORDEN: ");
        preorden(raiz);
        System.out.println();
    }
    
    private void preorden(Estructura nodo) {
        if (nodo != null) {
            nodo.mostrar();
            preorden(nodo.getIzquierda());
            preorden(nodo.getDerecha());
        }
    }
    
    public void mostrarArbol() {
        System.out.println("\nESTRUCTURA DEL ARBOL:");
        System.out.println();
        mostrarArbol(raiz, 0);
    }
    
    private void mostrarArbol(Estructura nodo, int nivel) {
        if (nodo != null) {
            mostrarArbol(nodo.getDerecha(), nivel + 1);
            
            for (int i = 0; i < nivel; i++) {
                System.out.print("    ");
            }
            
            System.out.println("[" + nodo.getCodigo() + "] " + nodo.getFruta());
            
            mostrarArbol(nodo.getIzquierda(), nivel + 1);
        }
    }
}