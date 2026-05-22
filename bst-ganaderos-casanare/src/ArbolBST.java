public class ArbolBST {

    private NodoAnimal raiz;

    public ArbolBST() {
        this.raiz = null;
    }

    // =========================
    // INSERTAR (SIN REPETIDOS)
    // =========================

    public boolean insertar(int codigoICA,
            String raza,
            double peso,
            int edad) {

        if (buscar(codigoICA) != null) {
            return false; // ya existe
        }

        NodoAnimal nuevo = new NodoAnimal(
                codigoICA, raza, peso, edad);

        raiz = insertarRec(raiz, nuevo);
        return true;
    }

    private NodoAnimal insertarRec(NodoAnimal nodo,
            NodoAnimal nuevo) {

        if (nodo == null) {
            return nuevo;
        }

        if (nuevo.getCodigoICA() < nodo.getCodigoICA()) {
            nodo.setIzquierdo(
                    insertarRec(nodo.getIzquierdo(), nuevo));
        } else {
            nodo.setDerecho(
                    insertarRec(nodo.getDerecho(), nuevo));
        }

        return nodo;
    }

    // =========================
    // BUSCAR
    // =========================

    public NodoAnimal buscar(int codigoICA) {

        NodoAnimal actual = raiz;

        while (actual != null) {

            if (codigoICA == actual.getCodigoICA()) {
                return actual;
            }

            if (codigoICA < actual.getCodigoICA()) {
                actual = actual.getIzquierdo();
            } else {
                actual = actual.getDerecho();
            }
        }

        return null;
    }

    // =========================
    // MODIFICAR
    // =========================

    public boolean modificar(int codigoActual,
            int nuevoCodigo,
            String nuevaRaza,
            double nuevoPeso,
            int nuevaEdad) {

        NodoAnimal n = buscar(codigoActual);

        if (n == null)
            return false;

        n.setCodigoICA(nuevoCodigo);
        n.setRaza(nuevaRaza);
        n.setPesoKg(nuevoPeso);
        n.setEdadMeses(nuevaEdad);

        return true;
    }

    // =========================
    // INORDEN
    // =========================

    public void inorden() {
        inordenRec(raiz);
    }

    private void inordenRec(NodoAnimal n) {

        if (n != null) {

            inordenRec(n.getIzquierdo());

            System.out.println(
                    n.getCodigoICA() + " | " +
                            n.getRaza() + " | " +
                            n.getPesoKg() + " | " +
                            n.getEdadMeses());

            inordenRec(n.getDerecho());
        }
    }

    // =========================
    // PREORDEN
    // =========================

    public void preorden() {
        preordenRec(raiz);
    }

    private void preordenRec(NodoAnimal n) {

        if (n != null) {

            System.out.println(
                    n.getCodigoICA() + " | " +
                            n.getRaza());

            preordenRec(n.getIzquierdo());
            preordenRec(n.getDerecho());
        }
    }

    // =========================
    // POSTORDEN
    // =========================

    public void postorden() {
        postordenRec(raiz);
    }

    private void postordenRec(NodoAnimal n) {

        if (n != null) {

            postordenRec(n.getIzquierdo());
            postordenRec(n.getDerecho());

            System.out.println(
                    n.getCodigoICA() + " | " +
                            n.getRaza());
        }
    }
}