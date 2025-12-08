/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package SwingDOM;

import javax.swing.*;
import javax.swing.tree.*;
import java.awt.*;
import java.awt.event.*;
/**
 * @author GTID141 
 * @author 1224100689.mla@gmail.com
 * @author miguel Lozano
 */

public class SimuladorDOM extends JFrame {
    
    // Componentes principales de la interfaz
    private JTree arbolDOM;
    private DefaultMutableTreeNode raiz;
    private DefaultTreeModel modeloArbol;
    private JTextArea vistaHTML;
    private JEditorPane vistaPrevia;
    private JComboBox<String> comboTipoNodo;
    private JTextField txtNombreNodo;
    private JTextField txtContenido;
    
    /**
     * Constructor principal - Inicializa la interfaz
     */
    public SimuladorDOM() {
        configurarVentana();
        inicializarComponentes();
        configurarLayout();
    }
    
    /**
     * Configura las propiedades básicas de la ventana
     */
    private void configurarVentana() {
        setTitle("Simulador DOM - Creación de Página Web");
        setSize(1600, 1000);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    
    /**
     * Inicializa todos los componentes de la interfaz
     */
    private void inicializarComponentes() {
        // Crear el árbol DOM con nodo raíz HTML
        raiz = new DefaultMutableTreeNode("html");
        modeloArbol = new DefaultTreeModel(raiz);
        arbolDOM = new JTree(modeloArbol);
        
        // Agregar estructura básica del DOM
        DefaultMutableTreeNode head = new DefaultMutableTreeNode("head");
        DefaultMutableTreeNode title = new DefaultMutableTreeNode("title: Mi Página Web");
        head.add(title);
        
        DefaultMutableTreeNode body = new DefaultMutableTreeNode("body");
        raiz.add(head);
        raiz.add(body);
        
        // Área de visualización HTML
        vistaHTML = new JTextArea();
        vistaHTML.setEditable(false);
        vistaHTML.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        // Vista previa renderizada
        vistaPrevia = new JEditorPane();
        vistaPrevia.setContentType("text/html");
        vistaPrevia.setEditable(false);
        
        // ComboBox para seleccionar tipo de nodo
        String[] tiposNodo = {"div", "p", "h1", "h2", "h3", "span", "button", "input", "a", "img"};
        comboTipoNodo = new JComboBox<>(tiposNodo);
        
        // Campos de texto para agregar nodos
        txtNombreNodo = new JTextField(10);
        txtContenido = new JTextField(15);
        
        actualizarVistaHTML();
    }
    
    /**
     * Configura el layout y disposición de componentes
     */
    private void configurarLayout() {
        setLayout(new BorderLayout(10, 10));
        
        // Panel izquierdo - Árbol DOM
        JPanel panelIzquierdo = new JPanel(new BorderLayout(5, 5));
        panelIzquierdo.setBorder(BorderFactory.createTitledBorder("Estructura DOM (Árbol)"));
        JScrollPane scrollArbol = new JScrollPane(arbolDOM);
        scrollArbol.setPreferredSize(new Dimension(400, 600));
        panelIzquierdo.add(scrollArbol, BorderLayout.CENTER);
        
        // Panel de controles para agregar/eliminar nodos
        JPanel panelControles = new JPanel();
        panelControles.setLayout(new BoxLayout(panelControles, BoxLayout.Y_AXIS));
        panelControles.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Fila 1: Tipo y ID/Clase
        JPanel fila1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        fila1.add(new JLabel("Tipo:"));
        fila1.add(comboTipoNodo);
        fila1.add(new JLabel("ID/Clase:"));
        fila1.add(txtNombreNodo);
        panelControles.add(fila1);
        
        // Fila 2: Contenido
        JPanel fila2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        fila2.add(new JLabel("Contenido:"));
        fila2.add(txtContenido);
        panelControles.add(fila2);
        
        // Fila 3: Botones
        JPanel fila3 = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        
        JButton btnAgregar = new JButton("Agregar Nodo");
        btnAgregar.setPreferredSize(new Dimension(140, 30));
        btnAgregar.addActionListener(e -> agregarNodo());
        
        JButton btnEliminar = new JButton("Eliminar Nodo");
        btnEliminar.setPreferredSize(new Dimension(140, 30));
        btnEliminar.addActionListener(e -> eliminarNodo());
        
        JButton btnLimpiar = new JButton("Limpiar Árbol");
        btnLimpiar.setPreferredSize(new Dimension(140, 30));
        btnLimpiar.addActionListener(e -> limpiarArbol());
        
        fila3.add(btnAgregar);
        fila3.add(btnEliminar);
        fila3.add(btnLimpiar);
        panelControles.add(fila3);
        
        panelIzquierdo.add(panelControles, BorderLayout.SOUTH);
        
        // Panel derecho - Vista HTML y Vista Previa
        JPanel panelDerecho = new JPanel(new BorderLayout());
        
        // Panel para código HTML
        JPanel panelHTML = new JPanel(new BorderLayout());
        panelHTML.setBorder(BorderFactory.createTitledBorder("Vista HTML Generada"));
        JScrollPane scrollHTML = new JScrollPane(vistaHTML);
        panelHTML.add(scrollHTML, BorderLayout.CENTER);
        
        // Panel para vista previa
        JPanel panelPrevia = new JPanel(new BorderLayout());
        panelPrevia.setBorder(BorderFactory.createTitledBorder("Vista Previa (Renderizada)"));
        JScrollPane scrollPrevia = new JScrollPane(vistaPrevia);
        panelPrevia.add(scrollPrevia, BorderLayout.CENTER);
        
        // Dividir el panel derecho verticalmente
        JSplitPane splitDerecho = new JSplitPane(JSplitPane.VERTICAL_SPLIT, 
                                                  panelHTML, panelPrevia);
        splitDerecho.setDividerLocation(400);
        splitDerecho.setResizeWeight(0.5);
        
        // Split principal (izquierda-derecha)
        JSplitPane splitPrincipal = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, 
                                                    panelIzquierdo, splitDerecho);
        splitPrincipal.setDividerLocation(500);
        splitPrincipal.setResizeWeight(0.35);
        add(splitPrincipal, BorderLayout.CENTER);
        
        // Panel superior con instrucciones
        JPanel panelInfo = new JPanel();
        panelInfo.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panelInfo.add(new JLabel("💡 Selecciona un nodo padre en el árbol y agrega elementos HTML"));
        add(panelInfo, BorderLayout.NORTH);
    }
    
    /**
     * Agrega un nuevo nodo al árbol DOM
     */
    private void agregarNodo() {
        // Obtener el nodo seleccionado como padre
        TreePath rutaSeleccionada = arbolDOM.getSelectionPath();
        if (rutaSeleccionada == null) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, selecciona un nodo padre en el árbol",
                "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        DefaultMutableTreeNode nodoPadre = 
            (DefaultMutableTreeNode) rutaSeleccionada.getLastPathComponent();
        
        // Crear el nuevo nodo con la información proporcionada
        String tipoElemento = (String) comboTipoNodo.getSelectedItem();
        String identificador = txtNombreNodo.getText().trim();
        String contenido = txtContenido.getText().trim();
        
        StringBuilder etiquetaNodo = new StringBuilder(tipoElemento);
        if (!identificador.isEmpty()) {
            etiquetaNodo.append(" [").append(identificador).append("]");
        }
        if (!contenido.isEmpty()) {
            etiquetaNodo.append(": ").append(contenido);
        }
        
        DefaultMutableTreeNode nuevoNodo = new DefaultMutableTreeNode(etiquetaNodo.toString());
        
        // Agregar el nodo al árbol
        nodoPadre.add(nuevoNodo);
        modeloArbol.reload(nodoPadre);
        
        // Expandir el nodo padre para mostrar el nuevo hijo
        arbolDOM.expandPath(rutaSeleccionada);
        
        // Actualizar la vista HTML
        actualizarVistaHTML();
        
        // Limpiar campos de entrada
        txtNombreNodo.setText("");
        txtContenido.setText("");
        
        JOptionPane.showMessageDialog(this, 
            "Nodo agregado exitosamente",
            "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Elimina el nodo seleccionado del árbol DOM
     */
    private void eliminarNodo() {
        TreePath rutaSeleccionada = arbolDOM.getSelectionPath();
        if (rutaSeleccionada == null) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, selecciona un nodo para eliminar",
                "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        DefaultMutableTreeNode nodoSeleccionado = 
            (DefaultMutableTreeNode) rutaSeleccionada.getLastPathComponent();
        
        // No permitir eliminar el nodo raíz
        if (nodoSeleccionado == raiz) {
            JOptionPane.showMessageDialog(this, 
                "No se puede eliminar el nodo raíz (html)",
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Confirmar eliminación
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Estás seguro de eliminar este nodo y todos sus hijos?",
            "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            modeloArbol.removeNodeFromParent(nodoSeleccionado);
            actualizarVistaHTML();
            JOptionPane.showMessageDialog(this, 
                "Nodo eliminado exitosamente",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * Limpia el árbol dejando solo la estructura básica
     */
    private void limpiarArbol() {
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Deseas limpiar todo el árbol y volver a la estructura básica?",
            "Confirmar Limpieza", JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            raiz.removeAllChildren();
            
            // Recrear estructura básica
            DefaultMutableTreeNode head = new DefaultMutableTreeNode("head");
            DefaultMutableTreeNode title = new DefaultMutableTreeNode("title: Mi Página Web");
            head.add(title);
            
            DefaultMutableTreeNode body = new DefaultMutableTreeNode("body");
            raiz.add(head);
            raiz.add(body);
            
            modeloArbol.reload();
            actualizarVistaHTML();
        }
    }
    
    /**
     * Actualiza la vista HTML y la vista previa
     */
    private void actualizarVistaHTML() {
        StringBuilder html = new StringBuilder();
        generarHTML(raiz, html, 0);
        String codigoHTML = html.toString();
        vistaHTML.setText(codigoHTML);
        
        // Actualizar vista previa renderizada
        actualizarVistaPrevia(codigoHTML);
    }
    
    /**
     * Actualiza la vista previa renderizada
     */
    private void actualizarVistaPrevia(String htmlCode) {
        // Crear HTML completo con estilos básicos
        String htmlCompleto = "<!DOCTYPE html>" +
                "<html>" +
                "<head>" +
                "<style>" +
                "body { font-family: Arial, sans-serif; padding: 15px; background-color: #f9f9f9; }" +
                "h1 { color: #2c3e50; border-bottom: 2px solid #3498db; padding-bottom: 10px; }" +
                "h2 { color: #34495e; }" +
                "h3 { color: #7f8c8d; }" +
                "p { line-height: 1.6; color: #333; }" +
                "div { margin: 10px 0; padding: 10px; background-color: white; border: 1px solid #ddd; border-radius: 5px; }" +
                "button { padding: 8px 15px; background-color: #3498db; color: white; border: none; border-radius: 4px; cursor: pointer; }" +
                "button:hover { background-color: #2980b9; }" +
                "input { padding: 8px; border: 1px solid #ddd; border-radius: 4px; margin: 5px 0; }" +
                "a { color: #3498db; text-decoration: none; }" +
                "a:hover { text-decoration: underline; }" +
                "span { background-color: #ecf0f1; padding: 2px 6px; border-radius: 3px; }" +
                "</style>" +
                "</head>" +
                htmlCode +
                "</html>";
        
        vistaPrevia.setText(htmlCompleto);
        vistaPrevia.setCaretPosition(0);
    }
    
    /**
     * Genera el código HTML recursivamente desde el árbol
     * @param nodo Nodo actual del árbol
     * @param html StringBuilder para construir el HTML
     * @param nivel Nivel de indentación
     */
    private void generarHTML(DefaultMutableTreeNode nodo, StringBuilder html, int nivel) {
        String etiqueta = nodo.getUserObject().toString();
        String indentacion = "  ".repeat(nivel);
        
        // Separar el tipo de elemento del contenido
        String[] partes = etiqueta.split(":", 2);
        String elemento = partes[0].trim();
        String contenido = partes.length > 1 ? partes[1].trim() : "";
        
        // Limpiar identificadores entre corchetes
        elemento = elemento.replaceAll("\\s*\\[.*?\\]", "");
        
        // Generar etiqueta de apertura
        html.append(indentacion).append("<").append(elemento).append(">");
        
        // Si tiene contenido y no tiene hijos, es un elemento simple
        if (!contenido.isEmpty() && nodo.isLeaf()) {
            html.append(contenido);
            html.append("</").append(elemento).append(">\n");
        } else {
            html.append("\n");
            
            // Agregar contenido si existe y tiene hijos
            if (!contenido.isEmpty()) {
                html.append(indentacion).append("  ").append(contenido).append("\n");
            }
            
            // Procesar hijos recursivamente
            for (int i = 0; i < nodo.getChildCount(); i++) {
                DefaultMutableTreeNode hijo = (DefaultMutableTreeNode) nodo.getChildAt(i);
                generarHTML(hijo, html, nivel + 1);
            }
            
            // Etiqueta de cierre
            html.append(indentacion).append("</").append(elemento).append(">\n");
        }
    }
    
    /**
     * Método principal para ejecutar la aplicación
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SimuladorDOM ventana = new SimuladorDOM();
            ventana.setVisible(true);
        });
    }
}