package com.grifo.arboles;

public class ArbolVentasABB {

    public static class NodoVenta {
        public int idVenta;
        public double montoSoles;
        public double galones;
        public NodoVenta izq;
        public NodoVenta der;

        public NodoVenta(int idVenta, double montoSoles, double galones) {
            this.idVenta = idVenta;
            this.montoSoles = montoSoles;
            this.galones = galones;
        }

        @Override
        public String toString() {
            return String.format("[Venta #%d | S/%.2f | %.2f gal]", idVenta, montoSoles, galones);
        }
    }

    private NodoVenta raiz;

    public void insertar(int idVenta, double montoSoles, double galones) {
        raiz = insertarRec(raiz, idVenta, montoSoles, galones);
    }

    private NodoVenta insertarRec(NodoVenta actual, int idVenta, double montoSoles, double galones) {
        if (actual == null) {
            return new NodoVenta(idVenta, montoSoles, galones);
        }
        if (idVenta < actual.idVenta) {
            actual.izq = insertarRec(actual.izq, idVenta, montoSoles, galones);
        } else if (idVenta > actual.idVenta) {
            actual.der = insertarRec(actual.der, idVenta, montoSoles, galones);
        } else {
            actual.montoSoles = montoSoles;
            actual.galones = galones;
        }
        return actual;
    }

    public NodoVenta buscar(int idVenta) {
        NodoVenta actual = raiz;
        while (actual != null) {
            if (idVenta == actual.idVenta) {
                return actual;
            }
            actual = (idVenta < actual.idVenta) ? actual.izq : actual.der;
        }
        return null;
    }

    public void eliminar(int idVenta) {
        raiz = eliminarRec(raiz, idVenta);
    }

    private NodoVenta eliminarRec(NodoVenta actual, int idVenta) {
        if (actual == null) {
            return null;
        }

        if (idVenta < actual.idVenta) {
            actual.izq = eliminarRec(actual.izq, idVenta);
        } else if (idVenta > actual.idVenta) {
            actual.der = eliminarRec(actual.der, idVenta);
        } else {
            // Caso 1: sin hijo izquierdo
            if (actual.izq == null) {
                return actual.der;
            }
            // Caso 2: sin hijo derecho
            if (actual.der == null) {
                return actual.izq;
            }
            // Caso 3: dos hijos -> reemplazar por el menor del subárbol derecho (sucesor inorden)
            NodoVenta sucesor = obtenerMinimo(actual.der);
            actual.idVenta = sucesor.idVenta;
            actual.montoSoles = sucesor.montoSoles;
            actual.galones = sucesor.galones;
            actual.der = eliminarRec(actual.der, sucesor.idVenta);
        }
        return actual;
    }

    private NodoVenta obtenerMinimo(NodoVenta nodo) {
        while (nodo.izq != null) {
            nodo = nodo.izq;
        }
        return nodo;
    }

    public void imprimirInorden() {
        inordenRec(raiz);
        System.out.println();
    }

    private void inordenRec(NodoVenta nodo) {
        if (nodo == null) return;
        inordenRec(nodo.izq);
        System.out.print(nodo + " ");
        inordenRec(nodo.der);
    }
}
