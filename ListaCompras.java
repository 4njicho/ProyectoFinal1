package ProyectoFinal1;

public class ListaCompras {
    Nodo cabeza;

    public ListaCompras() {
        cabeza = null;
    }

    public boolean agregar(Producto nuevo) {
        if (buscar(nuevo.getNombre()) != null) {
            return false;
        }
        Nodo nuevoNodo = new Nodo(nuevo);
        if (cabeza == null) {
            cabeza = nuevoNodo;
        } else {
            Nodo actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevoNodo);
        }
        return true;
    }

    public Producto buscar(String nombre) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.getDato().getNombre().equalsIgnoreCase(nombre)) {
                return actual.getDato();
            }
            actual = actual.getSiguiente();
        }
        return null;
    }

    public boolean eliminar(String nombre) {
        if (cabeza == null) return false;

        if (cabeza.getDato().getNombre().equalsIgnoreCase(nombre)) {
            cabeza = cabeza.getSiguiente();
            return true;
        }

        Nodo actual = cabeza;
        while (actual.getSiguiente() != null &&
               !actual.getSiguiente().getDato().getNombre().equalsIgnoreCase(nombre)) {
            actual = actual.getSiguiente();
        }

        if (actual.getSiguiente() != null) {
            actual.setSiguiente(actual.getSiguiente().getSiguiente());
            return true;
        }
        return false;
    }

    public void ordenarPorNombre() {
        if (cabeza == null || cabeza.getSiguiente() == null) return;
        for (Nodo i = cabeza; i != null; i = i.getSiguiente()) {
            for (Nodo j = i.getSiguiente(); j != null; j = j.getSiguiente()) {
                if (i.getDato().getNombre().compareToIgnoreCase(j.getDato().getNombre()) > 0) {
                    Producto temp = i.getDato();
                    i.setDato(j.getDato());
                    j.setDato(temp);
                }
            }
        }
    }

    public void ordenarPorCategoria() {
        if (cabeza == null || cabeza.getSiguiente() == null) return;
        for (Nodo i = cabeza; i != null; i = i.getSiguiente()) {
            for (Nodo j = i.getSiguiente(); j != null; j = j.getSiguiente()) {
                if (i.getDato().getCategoria().compareToIgnoreCase(j.getDato().getCategoria()) > 0) {
                    Producto temp = i.getDato();
                    i.setDato(j.getDato());
                    j.setDato(temp);
                }
            }
        }
    }

    public void ordenarPorPrioridad() {
        if (cabeza == null || cabeza.getSiguiente() == null) return;
        for (Nodo i = cabeza; i != null; i = i.getSiguiente()) {
            for (Nodo j = i.getSiguiente(); j != null; j = j.getSiguiente()) {
                if (i.getDato().getPrioridad() > j.getDato().getPrioridad()) {
                    Producto temp = i.getDato();
                    i.setDato(j.getDato());
                    j.setDato(temp);
                }
            }
        }
    }

    public double calcularTotal() {
        double total = 0;
        Nodo actual = cabeza;
        while (actual != null) {
            total += actual.getDato().getSubtotal();
            actual = actual.getSiguiente();
        }
        return total;
    }
}
