package ProyectoFinal1;

import javax.swing.*;
import java.awt.*;

public class Principal {
    private static ListaCompras lista = new ListaCompras();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> mostrarMenuPrincipal());
    }

    private static void mostrarMenuPrincipal() {
        while (true) {
            String opcion = (String) JOptionPane.showInputDialog(
                    null,
                    "=== LISTA DE COMPRAS INTELIGENTE ===\n\n" +
                    "1. Agregar producto\n" +
                    "2. Eliminar producto comprado\n" +
                    "3. Buscar producto\n" +
                    "4. Mostrar lista completa\n" +
                    "5. Ordenar por nombre\n" +
                    "6. Ordenar por categoria\n" +
                    "7. Ordenar por prioridad\n" +
                    "0. Salir\n\n" +
                    "Seleccione una opcion:",
                    "MENU PRINCIPAL",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    new String[]{"1", "2", "3", "4", "5", "6", "7", "0"},
                    "1"
            );

            if (opcion == null || opcion.equals("0")) {
                JOptionPane.showMessageDialog(null, "¡Gracias por usar el sistema!\nPrograma finalizado.");
                break;
            }

            switch (opcion) {
                case "1": agregarProducto(); break;
                case "2": eliminarProducto(); break;
                case "3": buscarProducto(); break;
                case "4": mostrarLista(); break;
                case "5": ordenarPorNombre(); break;
                case "6": ordenarPorCategoria(); break;
                case "7": ordenarPorPrioridad(); break;
            }
        }
    }

        private static void agregarProducto() {
        JFrame frame = new JFrame("Agregar Nuevo Producto");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));

        JTextField txtNombre = new JTextField();
        JTextField txtCantidad = new JTextField();
        JComboBox<String> cbUnidad = new JComboBox<>(new String[]{"Unidad", "Kg", "Litro", "Paquete", "Caja", "Gramo"});
        JTextField txtCategoria = new JTextField();
        JComboBox<String> cbPrioridad = new JComboBox<>(new String[]{"Alta", "Media", "Baja"});
        JTextField txtPrecio = new JTextField();

        panel.add(new JLabel("Nombre:")); panel.add(txtNombre);
        panel.add(new JLabel("Cantidad:")); panel.add(txtCantidad);
        panel.add(new JLabel("Unidad de Medida:")); panel.add(cbUnidad);
        panel.add(new JLabel("Categoria:")); panel.add(txtCategoria);
        panel.add(new JLabel("Prioridad:")); panel.add(cbPrioridad);
        panel.add(new JLabel("Precio unitario (S/):")); panel.add(txtPrecio);

        // ✅ Solicitar foco despues de que la ventana se muestre
        txtNombre.addAncestorListener(new javax.swing.event.AncestorListener() {
            @Override
            public void ancestorAdded(javax.swing.event.AncestorEvent event) {
                txtNombre.requestFocusInWindow();
            }
            @Override public void ancestorRemoved(javax.swing.event.AncestorEvent event) {}
            @Override public void ancestorMoved(javax.swing.event.AncestorEvent event) {}
        });

        int resultado = JOptionPane.showConfirmDialog(frame, panel, "Agregar Nuevo Producto", JOptionPane.OK_CANCEL_OPTION);

        frame.dispose();

        if (resultado == JOptionPane.OK_OPTION) {
            try {
                String nombre = txtNombre.getText().trim();
                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "❌ El nombre no puede estar vacio", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (lista.buscar(nombre) != null) {
                    JOptionPane.showMessageDialog(null, "❌ Este producto ya esta en la lista!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int cantidad = Integer.parseInt(txtCantidad.getText().trim());
                if (cantidad <= 0) {
                    JOptionPane.showMessageDialog(null, "❌ La cantidad debe ser mayor a cero", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String unidad = (String) cbUnidad.getSelectedItem();
                String categoria = txtCategoria.getText().trim();
                int prioridad = cbPrioridad.getSelectedIndex() + 1;
                double precio = Double.parseDouble(txtPrecio.getText().trim());
                if (precio <= 0) {
                    JOptionPane.showMessageDialog(null, "❌ El precio debe ser mayor a cero", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Producto nuevo = new Producto(nombre, cantidad, unidad, categoria, prioridad, precio);
                lista.agregar(nuevo);
                JOptionPane.showMessageDialog(null, "✅ Producto agregado correctamente!");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "❌ Ingrese valores numericos validos", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }


    private static void eliminarProducto() {
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del producto ya comprado:");
        if (nombre != null && !nombre.trim().isEmpty()) {
            if (lista.eliminar(nombre.trim())) {
                JOptionPane.showMessageDialog(null, "✅ Producto eliminado de la lista!");
            } else {
                JOptionPane.showMessageDialog(null, "❌ Producto no encontrado", "Informacion", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

        private static void buscarProducto() {
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del producto a buscar:");
        if (nombre != null && !nombre.trim().isEmpty()) {
            Producto p = lista.buscar(nombre.trim());
            if (p != null) {
                String[] niveles = {"Alta", "Media", "Baja"};
                String info = "✅  Producto encontrado:\n\n" +
                        "Nombre:       " + p.getNombre() + "\n\n" +
                        "Cantidad:     " + p.getCantidad() + " " + p.getUnidad() + "\n\n" +
                        "Categoria:    " + p.getCategoria() + "\n\n" +
                        "Prioridad:    " + niveles[p.getPrioridad() - 1] + "\n\n" +
                        "Precio:    S/ " + String.format("%.2f", p.getPrecio()) + "\n\n" +
                        "Subtotal:  S/ " + String.format("%.2f", p.getSubtotal());
                JOptionPane.showMessageDialog(null, info, "Resultado de Busqueda", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "❌ Producto no encontrado", "Informacion", JOptionPane.WARNING_MESSAGE);
            }
        }
    }


    private static void mostrarLista() {
        StringBuilder tabla = new StringBuilder();
        tabla.append("========================================================================================\n");
        tabla.append(String.format("%-15s %-8s %-8s %-12s %-10s %-10s %-10s%n",
                "NOMBRE", "CANT.", "UNIDAD", "CATEGORIA", "PRIORIDAD", "PRECIO", "SUBTOTAL"));
        tabla.append("----------------------------------------------------------------------------------------\n");

        Nodo actual = lista.cabeza;
        if (actual == null) {
            tabla.append("                La lista de compras esta vacia\n");
        } else {
            String[] niveles = {"Alta", "Media", "Baja"};
            while (actual != null) {
                Producto p = actual.getDato();
                tabla.append(String.format("%-15s %-8d %-8s %-12s %-10s S/%-9.2f S/%.2f%n",
                        p.getNombre(),
                        p.getCantidad(),
                        p.getUnidad(),
                        p.getCategoria(),
                        niveles[p.getPrioridad() - 1],
                        p.getPrecio(),
                        p.getSubtotal()));
                actual = actual.getSiguiente();
            }
        }
        tabla.append("========================================================================================\n");
        tabla.append(String.format("%-70s S/%.2f", "TOTAL ESTIMADO:", lista.calcularTotal()));

        JTextArea areaTexto = new JTextArea(tabla.toString());
        areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaTexto.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaTexto);
        scroll.setPreferredSize(new Dimension(650, 320));
        JOptionPane.showMessageDialog(null, scroll, "LISTA DE COMPRAS", JOptionPane.PLAIN_MESSAGE);
    }

    private static void ordenarPorNombre() {
        lista.ordenarPorNombre();
        JOptionPane.showMessageDialog(null, "✅ Lista ordenada por NOMBRE");
        mostrarLista();
    }

    private static void ordenarPorCategoria() {
        lista.ordenarPorCategoria();
        JOptionPane.showMessageDialog(null, "✅ Lista ordenada por CATEGORIA");
        mostrarLista();
    }

    private static void ordenarPorPrioridad() {
        lista.ordenarPorPrioridad();
        JOptionPane.showMessageDialog(null, "✅ Lista ordenada por PRIORIDAD");
        mostrarLista();
    }
}
