package com.grifo.arboles;

public class ArbolClientesAVL {

    public static class NodoCliente {
        public int codigoCliente;
        public String placa;
        public int altura;
        public NodoCliente izq;
        public NodoCliente der;

        public NodoCliente(int codigoCliente, String placa) {
            this.codigoCliente = codigoCliente;
            this.placa = placa;
            this.altura = 1;
        }

        @Override
        public String toString() {
            return "[Cliente #" + codigoCliente + " (" + placa + ") h=" + altura + "]";
        }
    }

    private NodoCliente raiz;

    private int altura(NodoCliente nodo) {
        return (nodo == null) ? 0 : nodo.altura;
    }

    private void actualizarAltura(NodoCliente nodo) {
        nodo.altura = 1 + Math.max(altura(nodo.izq), altura(nodo.der));
    }

    private int factorBalance(NodoCliente nodo) {
        return (nodo == null) ? 0 : altura(nodo.izq) - altura(nodo.der);
    }

    // Rotación simple a la derecha (caso LL)
    private NodoCliente rotarDerecha(NodoCliente y) {
        NodoCliente x = y.izq;
        NodoCliente t2 = x.der;

        x.der = y;
        y.izq = t2;

        actualizarAltura(y);
        actualizarAltura(x);
        return x;
    }

    // Rotación simple a la izquierda (caso RR)
    private NodoCliente rotarIzquierda(NodoCliente x) {
        NodoCliente y = x.der;
        NodoCliente t2 = y.izq;

        y.izq = x;
        x.der = t2;

        actualizarAltura(x);
        actualizarAltura(y);
        return y;
    }

    private NodoCliente rebalancear(NodoCliente nodo) {
        actualizarAltura(nodo);
        int fb = factorBalance(nodo);

        // Desbalance hacia la izquierda
        if (fb > 1) {
            if (factorBalance(nodo.izq) < 0) {
                // Rotación doble izquierda-derecha (LR)
                nodo.izq = rotarIzquierda(nodo.izq);
            }
            return rotarDerecha(nodo);
        }

        // Desbalance hacia la derecha
        if (fb < -1) {
            if (factorBalance(nodo.der) > 0) {
                // Rotación doble derecha-izquierda (RL)
                nodo.der = rotarDerecha(nodo.der);
            }
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    public void insertar(int codigoCliente, String placa) {
        raiz = insertarRec(raiz, codigoCliente, placa);
    }

    private NodoCliente insertarRec(NodoCliente actual, int codigoCliente, String placa) {
        if (actual == null) {
            return new NodoCliente(codigoCliente, placa);
        }

        if (codigoCliente < actual.codigoCliente) {
            actual.izq = insertarRec(actual.izq, codigoCliente, placa);
        } else if (codigoCliente > actual.codigoCliente) {
            actual.der = insertarRec(actual.der, codigoCliente, placa);
        } else {
            actual.placa = placa;
            return actual;
        }

        return rebalancear(actual);
    }

    public NodoCliente buscar(int codigoCliente) {
        NodoCliente actual = raiz;
        while (actual != null) {
            if (codigoCliente == actual.codigoCliente) {
                return actual;
            }
            actual = (codigoCliente < actual.codigoCliente) ? actual.izq : actual.der;
        }
        return null;
    }

    public void eliminar(int codigoCliente) {
        raiz = eliminarRec(raiz, codigoCliente);
    }

    private NodoCliente eliminarRec(NodoCliente actual, int codigoCliente) {
        if (actual == null) {
            return null;
        }

        if (codigoCliente < actual.codigoCliente) {
            actual.izq = eliminarRec(actual.izq, codigoCliente);
        } else if (codigoCliente > actual.codigoCliente) {
            actual.der = eliminarRec(actual.der, codigoCliente);
        } else {
            if (actual.izq == null || actual.der == null) {
                NodoCliente temp = (actual.izq != null) ? actual.izq : actual.der;
                actual = temp;
            } else {
                NodoCliente sucesor = obtenerMinimo(actual.der);
                actual.codigoCliente = sucesor.codigoCliente;
                actual.placa = sucesor.placa;
                actual.der = eliminarRec(actual.der, sucesor.codigoCliente);
            }
        }

        if (actual == null) {
            return null;
        }

        return rebalancear(actual);
    }

    private NodoCliente obtenerMinimo(NodoCliente nodo) {
        while (nodo.izq != null) {
            nodo = nodo.izq;
        }
        return nodo;
    }

    public void imprimirInorden() {
        inordenRec(raiz);
        System.out.println();
    }

    private void inordenRec(NodoCliente nodo) {
        if (nodo == null) return;
        inordenRec(nodo.izq);
        System.out.print(nodo + " ");
        inordenRec(nodo.der);
    }

    public void imprimirPreorden() {
        preordenRec(raiz);
        System.out.println();
    }

    private void preordenRec(NodoCliente nodo) {
        if (nodo == null) return;
        System.out.print(nodo + " ");
        preordenRec(nodo.izq);
        preordenRec(nodo.der);
    }
}
