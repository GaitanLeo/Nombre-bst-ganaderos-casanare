public class NodoAnimal {

    // === ATRIBUTOS ===

    private int codigoICA;
    private String raza;
    private double pesoKg;
    private int edadMeses;

    private NodoAnimal izquierdo;
    private NodoAnimal derecho;

    // === CONSTRUCTOR ===

    public NodoAnimal(int codigoICA,
            String raza,
            double pesoKg,
            int edadMeses) {

        this.codigoICA = codigoICA;
        this.raza = raza;
        this.pesoKg = pesoKg;
        this.edadMeses = edadMeses;

        this.izquierdo = null;
        this.derecho = null;
    }

    // === GETTERS Y SETTERS ===

    public int getCodigoICA() {
        return codigoICA;
    }

    public void setCodigoICA(int codigoICA) {
        this.codigoICA = codigoICA;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public int getEdadMeses() {
        return edadMeses;
    }

    public void setEdadMeses(int edadMeses) {
        this.edadMeses = edadMeses;
    }

    public NodoAnimal getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoAnimal izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoAnimal getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoAnimal derecho) {
        this.derecho = derecho;
    }
}