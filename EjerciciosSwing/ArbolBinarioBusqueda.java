/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package SwingDOM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
/**
 * @author GTID141 
 * @author 1224100689.mla@gmail.com
 * @author miguel Lozano
 */
public class ArbolBinarioBusqueda extends JFrame {
    
    // Clase interna para representar un nodo del árbol
    static class Nodo {
        int valor;
        Nodo izquierdo, derecho;
        boolean resaltado; // Para búsquedas
        
        Nodo(int valor) {
            this.valor = valor;
            this.izquierdo = null;
            this.derecho = null;
            this.resaltado = false;
        }
    }
    
    // Componentes de la interfaz
    private Nodo raiz;
    private JPanel panelDibujo;
    private JTextField txtValor;
    private JTextArea txtResultado;
    private JComboBox<String> comboPruebas;
    
    /**
     * Constructor principal
     */
    public ArbolBinarioBusqueda() {
        configurarVentana();
        inicializarComponentes();
        configurarLayout();
    }
    
    /**
     * Configura las propiedades de la ventana
     */
    private void configurarVentana() {
        setTitle("Árbol Binario de Búsqueda - Simulador Completo");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    
    /**
     * Inicializa todos los componentes
     */
    private void inicializarComponentes() {
        raiz = null;
        
        // Panel para dibujar el árbol
        panelDibujo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, 
                                    RenderingHints.VALUE_ANTIALIAS_ON);
                if (raiz != null) {
                    dibujarArbol(g2d, raiz, getWidth() / 2, 50, getWidth() / 4);
                }
            }
        };
        panelDibujo.setBackground(Color.WHITE);
        
        // Campo de texto para ingresar valores
        txtValor = new JTextField(10);
        
        // Área de resultados
        txtResultado = new JTextArea(8, 30);
        txtResultado.setEditable(false);
        txtResultado.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        // ComboBox con pruebas predefinidas
        String[] pruebas = {
            "Seleccionar Prueba...",
            "P1.1: Árbol Balanceado (50,30,70,20,40,60,80)",
            "P1.2: Degenerado Derecha (10,20,30,40,50,60,70)",
            "P1.3: Degenerado Izquierda (70,60,50,40,30,20,10)",
            "P1.4: Duplicados (50,50)"
        };
        comboPruebas = new JComboBox<>(pruebas);
    }
    
    /**
     * Configura el layout de la aplicación
     */
    private void configurarLayout() {
        setLayout(new BorderLayout(10, 10));
        
        // Panel superior con controles
        JPanel panelSuperior = new JPanel(new FlowLayout());
        panelSuperior.add(new JLabel("Valor:"));
        panelSuperior.add(txtValor);
        
        JButton btnInsertar = new JButton("Insertar");
        btnInsertar.addActionListener(e -> insertarValor());
        
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(e -> eliminarValor());
        
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> buscarValor());
        
        JButton btnLimpiar = new JButton("Limpiar Árbol");
        btnLimpiar.addActionListener(e -> limpiarArbol());
        
        panelSuperior.add(btnInsertar);
        panelSuperior.add(btnEliminar);
        panelSuperior.add(btnBuscar);
        panelSuperior.add(btnLimpiar);
        
        add(panelSuperior, BorderLayout.NORTH);
        
        // Panel central con el árbol
        JScrollPane scrollArbol = new JScrollPane(panelDibujo);
        scrollArbol.setBorder(BorderFactory.createTitledBorder("Visualización del Árbol"));
        add(scrollArbol, BorderLayout.CENTER);
        
        // Panel inferior con recorridos y pruebas
        JPanel panelInferior = new JPanel(new BorderLayout());
        
        JPanel panelRecorridos = new JPanel(new FlowLayout());
        JButton btnInorden = new JButton("InOrden");
        btnInorden.addActionListener(e -> mostrarInorden());
        
        JButton btnPreorden = new JButton("PreOrden");
        btnPreorden.addActionListener(e -> mostrarPreorden());
        
        JButton btnPostorden = new JButton("PostOrden");
        btnPostorden.addActionListener(e -> mostrarPostorden());
        
        panelRecorridos.add(new JLabel("Recorridos:"));
        panelRecorridos.add(btnInorden);
        panelRecorridos.add(btnPreorden);
        panelRecorridos.add(btnPostorden);
        
        JPanel panelPruebas = new JPanel(new FlowLayout());
        panelPruebas.add(new JLabel("Pruebas Automáticas:"));
        panelPruebas.add(comboPruebas);
        
        JButton btnEjecutarPrueba = new JButton("Ejecutar Prueba");
        btnEjecutarPrueba.addActionListener(e -> ejecutarPrueba());
        panelPruebas.add(btnEjecutarPrueba);
        
        JPanel panelControlesInf = new JPanel(new GridLayout(2, 1));
        panelControlesInf.add(panelRecorridos);
        panelControlesInf.add(panelPruebas);
        
        panelInferior.add(panelControlesInf, BorderLayout.NORTH);
        panelInferior.add(new JScrollPane(txtResultado), BorderLayout.CENTER);
        
        add(panelInferior, BorderLayout.SOUTH);
    }
    
    /**
     * Inserta un valor en el árbol
     */
    private void insertarValor() {
        try {
            int valor = Integer.parseInt(txtValor.getText().trim());
            raiz = insertar(raiz, valor);
            limpiarResaltado(raiz);
            panelDibujo.repaint();
            txtResultado.append("✓ Insertado: " + valor + "\n");
            txtValor.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, ingresa un número válido", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Método recursivo para insertar un nodo
     */
    private Nodo insertar(Nodo nodo, int valor) {
        if (nodo == null) {
            return new Nodo(valor);
        }
        
        if (valor < nodo.valor) {
            nodo.izquierdo = insertar(nodo.izquierdo, valor);
        } else if (valor > nodo.valor) {
            nodo.derecho = insertar(nodo.derecho, valor);
        } else {
            txtResultado.append("⚠ Valor duplicado, no se inserta: " + valor + "\n");
        }
        
        return nodo;
    }
    
    /**
     * Elimina un valor del árbol
     */
    private void eliminarValor() {
        try {
            int valor = Integer.parseInt(txtValor.getText().trim());
            raiz = eliminar(raiz, valor);
            limpiarResaltado(raiz);
            panelDibujo.repaint();
            txtResultado.append("✓ Eliminado: " + valor + "\n");
            txtValor.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, ingresa un número válido", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Método recursivo para eliminar un nodo
     */
    private Nodo eliminar(Nodo nodo, int valor) {
        if (nodo == null) {
            txtResultado.append("✗ Valor no encontrado: " + valor + "\n");
            return null;
        }
        
        if (valor < nodo.valor) {
            nodo.izquierdo = eliminar(nodo.izquierdo, valor);
        } else if (valor > nodo.valor) {
            nodo.derecho = eliminar(nodo.derecho, valor);
        } else {
            // Caso 1: Nodo hoja (sin hijos)
            if (nodo.izquierdo == null && nodo.derecho == null) {
                return null;
            }
            // Caso 2: Nodo con un solo hijo
            if (nodo.izquierdo == null) {
                return nodo.derecho;
            }
            if (nodo.derecho == null) {
                return nodo.izquierdo;
            }
            // Caso 3: Nodo con dos hijos
            int sucesor = encontrarMinimo(nodo.derecho);
            nodo.valor = sucesor;
            nodo.derecho = eliminar(nodo.derecho, sucesor);
        }
        
        return nodo;
    }
    
    /**
     * Encuentra el valor mínimo en un subárbol
     */
    private int encontrarMinimo(Nodo nodo) {
        while (nodo.izquierdo != null) {
            nodo = nodo.izquierdo;
        }
        return nodo.valor;
    }
    
    /**
     * Busca un valor en el árbol y lo resalta
     */
    private void buscarValor() {
        try {
            int valor = Integer.parseInt(txtValor.getText().trim());
            limpiarResaltado(raiz);
            boolean encontrado = buscar(raiz, valor);
            panelDibujo.repaint();
            
            if (encontrado) {
                txtResultado.append("✓ Encontrado: " + valor + " (resaltado en rojo)\n");
            } else {
                txtResultado.append("✗ No encontrado: " + valor + "\n");
            }
            txtValor.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, ingresa un número válido", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Busca un valor y lo marca como resaltado
     */
    private boolean buscar(Nodo nodo, int valor) {
        if (nodo == null) {
            return false;
        }
        
        if (valor == nodo.valor) {
            nodo.resaltado = true;
            return true;
        }
        
        if (valor < nodo.valor) {
            return buscar(nodo.izquierdo, valor);
        } else {
            return buscar(nodo.derecho, valor);
        }
    }
    
    /**
     * Limpia el resaltado de todos los nodos
     */
    private void limpiarResaltado(Nodo nodo) {
        if (nodo != null) {
            nodo.resaltado = false;
            limpiarResaltado(nodo.izquierdo);
            limpiarResaltado(nodo.derecho);
        }
    }
    
    /**
     * Muestra el recorrido InOrden
     */
    private void mostrarInorden() {
        txtResultado.append("\n--- Recorrido InOrden ---\n");
        ArrayList<Integer> valores = new ArrayList<>();
        inorden(raiz, valores);
        txtResultado.append(valores.toString() + "\n");
    }
    
    /**
     * Recorrido InOrden recursivo
     */
    private void inorden(Nodo nodo, ArrayList<Integer> valores) {
        if (nodo != null) {
            inorden(nodo.izquierdo, valores);
            valores.add(nodo.valor);
            inorden(nodo.derecho, valores);
        }
    }
    
    /**
     * Muestra el recorrido PreOrden
     */
    private void mostrarPreorden() {
        txtResultado.append("\n--- Recorrido PreOrden ---\n");
        ArrayList<Integer> valores = new ArrayList<>();
        preorden(raiz, valores);
        txtResultado.append(valores.toString() + "\n");
    }
    
    /**
     * Recorrido PreOrden recursivo
     */
    private void preorden(Nodo nodo, ArrayList<Integer> valores) {
        if (nodo != null) {
            valores.add(nodo.valor);
            preorden(nodo.izquierdo, valores);
            preorden(nodo.derecho, valores);
        }
    }
    
    /**
     * Muestra el recorrido PostOrden
     */
    private void mostrarPostorden() {
        txtResultado.append("\n--- Recorrido PostOrden ---\n");
        ArrayList<Integer> valores = new ArrayList<>();
        postorden(raiz, valores);
        txtResultado.append(valores.toString() + "\n");
    }
    
    /**
     * Recorrido PostOrden recursivo
     */
    private void postorden(Nodo nodo, ArrayList<Integer> valores) {
        if (nodo != null) {
            postorden(nodo.izquierdo, valores);
            postorden(nodo.derecho, valores);
            valores.add(nodo.valor);
        }
    }
    
    /**
     * Ejecuta una prueba predefinida
     */
    private void ejecutarPrueba() {
        int seleccion = comboPruebas.getSelectedIndex();
        if (seleccion == 0) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, selecciona una prueba", 
                "Información", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        limpiarArbol();
        txtResultado.append("\n=== EJECUTANDO PRUEBA ===\n");
        
        int[] valores = {};
        switch (seleccion) {
            case 1: // P1.1
                valores = new int[]{50, 30, 70, 20, 40, 60, 80};
                txtResultado.append("P1.1: Árbol Balanceado\n");
                break;
            case 2: // P1.2
                valores = new int[]{10, 20, 30, 40, 50, 60, 70};
                txtResultado.append("P1.2: Degenerado Derecha\n");
                break;
            case 3: // P1.3
                valores = new int[]{70, 60, 50, 40, 30, 20, 10};
                txtResultado.append("P1.3: Degenerado Izquierda\n");
                break;
            case 4: // P1.4
                valores = new int[]{50, 50};
                txtResultado.append("P1.4: Manejo de Duplicados\n");
                break;
        }
        
        for (int v : valores) {
            raiz = insertar(raiz, v);
        }
        
        panelDibujo.repaint();
        txtResultado.append("Valores insertados: ");
        for (int v : valores) {
            txtResultado.append(v + " ");
        }
        txtResultado.append("\n");
    }
    
    /**
     * Limpia el árbol completamente
     */
    private void limpiarArbol() {
        raiz = null;
        panelDibujo.repaint();
        txtResultado.setText(""); txtResultado.append("Árbol limpiado\n");
    }
    
    /**
     * Dibuja el árbol recursivamente
     */
    private void dibujarArbol(Graphics2D g, Nodo nodo, int x, int y, int separacion) {
        if (nodo == null) return;
        
        // Dibujar líneas a los hijos
        if (nodo.izquierdo != null) {
            g.setColor(Color.BLACK);
            g.drawLine(x, y, x - separacion, y + 80);
            dibujarArbol(g, nodo.izquierdo, x - separacion, y + 80, separacion / 2);
        }
        
        if (nodo.derecho != null) {
            g.setColor(Color.BLACK);
            g.drawLine(x, y, x + separacion, y + 80);
            dibujarArbol(g, nodo.derecho, x + separacion, y + 80, separacion / 2);
        }
        
        // Dibujar el nodo
        if (nodo.resaltado) {
            g.setColor(Color.RED);
        } else {
            g.setColor(new Color(100, 150, 255));
        }
        g.fillOval(x - 20, y - 20, 40, 40);
        
        g.setColor(Color.BLACK);
        g.drawOval(x - 20, y - 20, 40, 40);
        
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        String texto = String.valueOf(nodo.valor);
        FontMetrics fm = g.getFontMetrics();
        int textoX = x - fm.stringWidth(texto) / 2;
        int textoY = y + fm.getAscent() / 2 - 2;
        g.drawString(texto, textoX, textoY);
    }
    
    /**
     * Método principal
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ArbolBinarioBusqueda ventana = new ArbolBinarioBusqueda();
            ventana.setVisible(true);
        });
    }
}
