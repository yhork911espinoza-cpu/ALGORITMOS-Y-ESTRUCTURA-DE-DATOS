package com.grifo.arboles;

import java.util.LinkedList;
import java.util.Queue;

public class ArbolSurtidoresBinario {

    public static class NodoSurtidor {
        public int codigo;
        public String combustible;
        public NodoSurtidor izq;
        public NodoSurtidor der;

        public NodoSurtidor(int codigo, String combustible) {
            this.codigo = codigo;
            this.combustible = combustible;
        }

        @Override
        public String toString() {
            return "[Surtidor #" + codigo + " - " + combustible + "]";
        }
    }

    private NodoSurtidor raiz;

    public void insertarPorNivel(int codigo, String combustible) {
        NodoSurtidor nuevo = new NodoSurtidor(codigo, combustible);
        if (raiz == null) {
            raiz = nuevo;
            return;
        }

        Queue<NodoSurtidor> cola = new LinkedList<>();
        cola.add(raiz);

        while (!cola.isEmpty()) {
            NodoSurtidor actual = cola.poll();
            if (actual.izq == null) {
                actual.izq = nuevo;
                return;
            } else {
                cola.add(actual.izq);
            }

            if (actual.der == null) {
                actual.der = nuevo;
                return;
            } else {
                cola.add(actual.der);
            }
        }
    }

    public NodoSurtidor buscar(int codigo) {
        return buscarRec(raiz, codigo);
    }

    private NodoSurtidor buscarRec(NodoSurtidor actual, int codigo) {
        if (actual == null) {
            return null;
        }
        if (actual.codigo == codigo) {
            return actual;
        }
        NodoSurtidor enIzq = buscarRec(actual.izq, codigo);
        if (enIzq != null) {
            return enIzq;
        }
        return buscarRec(actual.der, codigo);
    }

    public boolean eliminar(int codigo) {
        if (raiz == null) {
            return false;
        }
        if (raiz.izq == null && raiz.der == null) {
            if (raiz.codigo == codigo) {
                raiz = null;
                return true;
            }
            return false;
        }

        Queue<NodoSurtidor> cola = new LinkedList<>();
        cola.add(raiz);
        NodoSurtidor objetivo = null;
        NodoSurtidor ultimo = null;

        while (!cola.isEmpty()) {
            ultimo = cola.poll();
            if (ultimo.codigo == codigo) {
                objetivo = ultimo;
            }
            if (ultimo.izq != null) {
                cola.add(ultimo.izq);
            }
            if (ultimo.der != null) {
                cola.add(ultimo.der);
            }
        }

        if (objetivo == null) {
            return false;
        }

        objetivo.codigo = ultimo.codigo;
        objetivo.combustible = ultimo.combustible;
        eliminarUltimoNodo(ultimo);
        return true;
    }

    private void eliminarUltimoNodo(NodoSurtidor objetivoUltimo) {
        Queue<NodoSurtidor> cola = new LinkedList<>();
        cola.add(raiz);

        while (!cola.isEmpty()) {
            NodoSurtidor actual = cola.poll();
            if (actual.izq != null) {
                if (actual.izq == objetivoUltimo) {
                    actual.izq = null;
                    return;
                }
                cola.add(actual.izq);
            }
            if (actual.der != null) {
                if (actual.der == objetivoUltimo) {
                    actual.der = null;
                    return;
                }
                cola.add(actual.der);
            }
        }
    }

    public void recorridoInorden() {
        inordenRec(raiz);
        System.out.println();
    }

    private void inordenRec(NodoSurtidor nodo) {
        if (nodo == null) return;
        inordenRec(nodo.izq);
        System.out.print(nodo + " ");
        inordenRec(nodo.der);
    }

    public void recorridoPreorden() {
        preordenRec(raiz);
        System.out.println();
    }

    private void preordenRec(NodoSurtidor nodo) {
        if (nodo == null) return;
        System.out.print(nodo + " ");
        preordenRec(nodo.izq);
        preordenRec(nodo.der);
    }

    public void recorridoPostorden() {
        postordenRec(raiz);
        System.out.println();
    }

    private void postordenRec(NodoSurtidor nodo) {
        if (nodo == null) return;
        postordenRec(nodo.izq);
        postordenRec(nodo.der);
        System.out.print(nodo + " ");
    }

    public void recorridoPorNiveles() {
        if (raiz == null) {
            System.out.println("(vacío)");
            return;
        }
        Queue<NodoSurtidor> cola = new LinkedList<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            NodoSurtidor actual = cola.poll();
            System.out.print(actual + " ");
            if (actual.izq != null) cola.add(actual.izq);
            if (actual.der != null) cola.add(actual.der);
        }
        System.out.println();
    }
}
