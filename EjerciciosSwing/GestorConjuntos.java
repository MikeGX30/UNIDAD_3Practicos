/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package SwingDOM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

/**
 * @author GTID141 
 * @author 1224100689.mla@gmail.com
 * @author miguel Lozano
 */

public class GestorConjuntos extends JFrame {
    
    // Conjuntos principales para gestionar estudiantes
    private Set<String> conjuntoA; // Estudiantes de Matemáticas
    private Set<String> conjuntoB; // Estudiantes de Programación
    private Set<String> conjuntoUniversal; // Todos los estudiantes registrados
    
    // Componentes de la interfaz
    private JTextArea txtConjuntoA;
    private JTextArea txtConjuntoB;
    private JTextArea txtResultado;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtMatricula;
    private JTextField txtCarrera;
    private JTextField txtSemestre;
    private JComboBox<String> comboConjunto;
    
    /**
     * Constructor principal
     */
    public GestorConjuntos() {
        inicializarConjuntos();
        configurarVentana();
        inicializarComponentes();
        configurarLayout();
        actualizarVistas();
    }
    
    /**
     * Inicializa los conjuntos con datos de ejemplo
     */
    private void inicializarConjuntos() {
        // Usar HashSet para mantener elementos únicos sin orden específico
        conjuntoA = new HashSet<>();
        conjuntoB = new HashSet<>();
        conjuntoUniversal = new TreeSet<>(); // TreeSet mantiene orden alfabético
        
        // Datos de ejemplo - Estudiantes de Matemáticas (Conjunto A)
        conjuntoA.add("Juan Pérez [M001] - Ing.Sistemas - 3°");
        conjuntoA.add("María García [M002] - Matemáticas - 4°");
        conjuntoA.add("Carlos López [M003] - Física - 2°");
        conjuntoA.add("Ana Martínez [M004] - Ing.Sistemas - 3°");
        
        // Datos de ejemplo - Estudiantes de Programación (Conjunto B)
        conjuntoB.add("Juan Pérez [M001] - Ing.Sistemas - 3°");
        conjuntoB.add("Pedro Sánchez [M005] - Ing.Computación - 2°");
        conjuntoB.add("Ana Martínez [M004] - Ing.Sistemas - 3°");
        conjuntoB.add("Luis Rodríguez [M006] - Ing.Software - 4°");
        
        // Conjunto universal con todos los estudiantes
        conjuntoUniversal.addAll(conjuntoA);
        conjuntoUniversal.addAll(conjuntoB);
    }
    
    /**
     * Configura las propiedades de la ventana principal
     */
    private void configurarVentana() {
        setTitle("Gestor de Conjuntos - Sistema de Estudiantes");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    
    /**
     * Inicializa todos los componentes de la interfaz
     */
    private void inicializarComponentes() {
        // Áreas de texto para mostrar los conjuntos
        txtConjuntoA = new JTextArea(10, 30);
        txtConjuntoA.setEditable(false);
        txtConjuntoA.setFont(new Font("Monospaced", Font.PLAIN, 11));
        txtConjuntoA.setBorder(BorderFactory.createTitledBorder(
            "Conjunto A: Estudiantes de Matemáticas"));
        
        txtConjuntoB = new JTextArea(10, 30);
        txtConjuntoB.setEditable(false);
        txtConjuntoB.setFont(new Font("Monospaced", Font.PLAIN, 11));
        txtConjuntoB.setBorder(BorderFactory.createTitledBorder(
            "Conjunto B: Estudiantes de Programación"));
        
        txtResultado = new JTextArea(10, 30);
        txtResultado.setEditable(false);
        txtResultado.setFont(new Font("Monospaced", Font.PLAIN, 11));
        txtResultado.setBorder(BorderFactory.createTitledBorder(
            "Resultado de Operaciones"));
        
        // Campos de texto para los 5 datos del estudiante
        txtNombre = new JTextField(15);
        txtApellido = new JTextField(15);
        txtMatricula = new JTextField(10);
        txtCarrera = new JTextField(20);
        txtSemestre = new JTextField(5);
        
        // ComboBox para seleccionar conjunto
        String[] opciones = {"Conjunto A (Matemáticas)", "Conjunto B (Programación)"};
        comboConjunto = new JComboBox<>(opciones);
    }
    
    /**
     * Configura el layout y organización de componentes
     */
    private void configurarLayout() {
        setLayout(new BorderLayout(10, 10));
        
        // Panel superior con información
        JPanel panelInfo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelInfo.add(new JLabel("📚 Sistema de Gestión de Estudiantes por Curso"));
        add(panelInfo, BorderLayout.NORTH);
        
        // Panel central con los conjuntos
        JPanel panelConjuntos = new JPanel(new GridLayout(1, 3, 10, 0));
        panelConjuntos.add(new JScrollPane(txtConjuntoA));
        panelConjuntos.add(new JScrollPane(txtConjuntoB));
        panelConjuntos.add(new JScrollPane(txtResultado));
        add(panelConjuntos, BorderLayout.CENTER);
        
        // Panel inferior con controles
        JPanel panelInferior = new JPanel(new BorderLayout(5, 5));
        
        // Formulario para agregar estudiantes
        JPanel panelFormulario = new JPanel(new GridLayout(6, 2, 5, 5));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Agregar Estudiante"));
        
        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);
        panelFormulario.add(new JLabel("Apellido:"));
        panelFormulario.add(txtApellido);
        panelFormulario.add(new JLabel("Matrícula:"));
        panelFormulario.add(txtMatricula);
        panelFormulario.add(new JLabel("Carrera:"));
        panelFormulario.add(txtCarrera);
        panelFormulario.add(new JLabel("Semestre:"));
        panelFormulario.add(txtSemestre);
        panelFormulario.add(new JLabel("Agregar a:"));
        panelFormulario.add(comboConjunto);
        
        // Botones de operaciones básicas
        JPanel panelBotones1 = new JPanel(new GridLayout(3, 2, 5, 5));
        panelBotones1.setBorder(BorderFactory.createTitledBorder("Operaciones Básicas"));
        
        JButton btnAgregar = new JButton("➕ Agregar");
        btnAgregar.addActionListener(e -> agregarEstudiante());
        
        JButton btnEliminar = new JButton("➖ Eliminar");
        btnEliminar.addActionListener(e -> eliminarEstudiante());
        
        JButton btnBuscar = new JButton("🔍 Buscar");
        btnBuscar.addActionListener(e -> buscarEstudiante());
        
        JButton btnTamanio = new JButton("📊 Tamaño");
        btnTamanio.addActionListener(e -> mostrarTamanio());
        
        JButton btnVaciar = new JButton("🗑️ Vaciar");
        btnVaciar.addActionListener(e -> vaciarConjunto());
        
        JButton btnLimpiar = new JButton("🔄 Limpiar Todo");
        btnLimpiar.addActionListener(e -> limpiarTodo());
        
        panelBotones1.add(btnAgregar);
        panelBotones1.add(btnEliminar);
        panelBotones1.add(btnBuscar);
        panelBotones1.add(btnTamanio);
        panelBotones1.add(btnVaciar);
        panelBotones1.add(btnLimpiar);
        
        // Botones de operaciones de conjuntos
        JPanel panelBotones2 = new JPanel(new GridLayout(3, 2, 5, 5));
        panelBotones2.setBorder(BorderFactory.createTitledBorder("Operaciones de Conjuntos"));
        
        JButton btnUnion = new JButton("∪ Unión");
        btnUnion.addActionListener(e -> operacionUnion());
        
        JButton btnInterseccion = new JButton("∩ Intersección");
        btnInterseccion.addActionListener(e -> operacionInterseccion());
        
        JButton btnDiferencia = new JButton("− Diferencia A-B");
        btnDiferencia.addActionListener(e -> operacionDiferencia());
        
        JButton btnDiferenciaSimetrica = new JButton("△ Dif. Simétrica");
        btnDiferenciaSimetrica.addActionListener(e -> operacionDiferenciaSimetrica());
        
        JButton btnSubconjunto = new JButton("⊆ Es Subconjunto");
        btnSubconjunto.addActionListener(e -> verificarSubconjunto());
        
        JButton btnDisjuntos = new JButton("⊥ Son Disjuntos");
        btnDisjuntos.addActionListener(e -> verificarDisjuntos());
        
        panelBotones2.add(btnUnion);
        panelBotones2.add(btnInterseccion);
        panelBotones2.add(btnDiferencia);
        panelBotones2.add(btnDiferenciaSimetrica);
        panelBotones2.add(btnSubconjunto);
        panelBotones2.add(btnDisjuntos);
        
        // Organizar paneles inferiores
        JPanel panelControles = new JPanel(new GridLayout(1, 3, 10, 0));
        panelControles.add(panelFormulario);
        panelControles.add(panelBotones1);
        panelControles.add(panelBotones2);
        
        panelInferior.add(panelControles, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);
    }
    
    /**
     * Operación 1: Agregar un estudiante al conjunto seleccionado
     */
    private void agregarEstudiante() {
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String matricula = txtMatricula.getText().trim();
        String carrera = txtCarrera.getText().trim();
        String semestre = txtSemestre.getText().trim();
        
        if (nombre.isEmpty() || apellido.isEmpty() || matricula.isEmpty() || 
            carrera.isEmpty() || semestre.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, completa todos los campos", 
                "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String estudiante = nombre + " " + apellido + " [" + matricula + "] - " + 
                           carrera + " - " + semestre + "°";
        
        Set<String> conjunto = comboConjunto.getSelectedIndex() == 0 ? conjuntoA : conjuntoB;
        
        boolean agregado = conjunto.add(estudiante);
        conjuntoUniversal.add(estudiante);
        
        if (agregado) {
            JOptionPane.showMessageDialog(this, 
                "Estudiante agregado exitosamente", 
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            actualizarVistas();
        } else {
            JOptionPane.showMessageDialog(this, 
                "El estudiante ya existe en este conjunto", 
                "Duplicado", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    /**
     * Operación 2: Eliminar un estudiante buscando por matrícula
     */
    private void eliminarEstudiante() {
        String matricula = txtMatricula.getText().trim();
        
        if (matricula.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, ingresa la matrícula del estudiante", 
                "Campo Vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Set<String> conjunto = comboConjunto.getSelectedIndex() == 0 ? conjuntoA : conjuntoB;
        
        boolean eliminado = false;
        String estudianteEliminado = null;
        
        for (String est : conjunto) {
            if (est.contains("[" + matricula + "]")) {
                estudianteEliminado = est;
                eliminado = true;
                break;
            }
        }
        
        if (eliminado) {
            conjunto.remove(estudianteEliminado);
            JOptionPane.showMessageDialog(this, 
                "Estudiante eliminado: " + estudianteEliminado, 
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
            actualizarVistas();
        } else {
            JOptionPane.showMessageDialog(this, 
                "No se encontró estudiante con matrícula: " + matricula, 
                "No Encontrado", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Operación 3: Buscar un estudiante por matrícula
     */
    private void buscarEstudiante() {
        String matricula = txtMatricula.getText().trim();
        
        if (matricula.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, ingresa una matrícula", 
                "Campo Vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        StringBuilder resultado = new StringBuilder();
        resultado.append("=== BÚSQUEDA POR MATRÍCULA: ").append(matricula).append(" ===\n\n");
        
        boolean encontrado = false;
        
        for (String est : conjuntoA) {
            if (est.contains("[" + matricula + "]")) {
                resultado.append("✓ En Matemáticas:\n").append(est).append("\n\n");
                encontrado = true;
            }
        }
        
        for (String est : conjuntoB) {
            if (est.contains("[" + matricula + "]")) {
                resultado.append("✓ En Programación:\n").append(est).append("\n\n");
                encontrado = true;
            }
        }
        
        if (!encontrado) {
            resultado.append("✗ No se encontró ningún estudiante\n");
        }
        
        txtResultado.setText(resultado.toString());
    }
    
    /**
     * Operación 4: Mostrar el tamaño de los conjuntos
     */
    private void mostrarTamanio() {
        StringBuilder resultado = new StringBuilder();
        resultado.append("=== TAMAÑO DE CONJUNTOS ===\n\n");
        resultado.append("Conjunto A (Matemáticas): ").append(conjuntoA.size()).append(" estudiantes\n");
        resultado.append("Conjunto B (Programación): ").append(conjuntoB.size()).append(" estudiantes\n");
        resultado.append("Conjunto Universal: ").append(conjuntoUniversal.size()).append(" estudiantes\n\n");
        
        resultado.append("Estado:\n");
        resultado.append("- Conjunto A vacío: ").append(conjuntoA.isEmpty() ? "Sí" : "No").append("\n");
        resultado.append("- Conjunto B vacío: ").append(conjuntoB.isEmpty() ? "Sí" : "No").append("\n");
        
        txtResultado.setText(resultado.toString());
    }
    
    /**
     * Operación 5: Vaciar el conjunto seleccionado
     */
    private void vaciarConjunto() {
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Estás seguro de vaciar este conjunto?",
            "Confirmar Vaciado", JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            Set<String> conjunto = comboConjunto.getSelectedIndex() == 0 ? conjuntoA : conjuntoB;
            conjunto.clear();
            actualizarVistas();
            JOptionPane.showMessageDialog(this, 
                "Conjunto vaciado exitosamente", 
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * Limpiar todos los conjuntos y reiniciar con datos de ejemplo
     */
    private void limpiarTodo() {
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Deseas reiniciar todos los conjuntos con datos de ejemplo?",
            "Confirmar Reinicio", JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            inicializarConjuntos();
            actualizarVistas();
            JOptionPane.showMessageDialog(this, 
                "Conjuntos reiniciados con datos de ejemplo", 
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * Operación 6: Unión de conjuntos (A ∪ B)
     */
    private void operacionUnion() {
        Set<String> union = new HashSet<>(conjuntoA);
        union.addAll(conjuntoB);
        
        StringBuilder resultado = new StringBuilder();
        resultado.append("=== UNIÓN (A ∪ B) ===\n");
        resultado.append("Estudiantes en Matemáticas O Programación (o ambos)\n\n");
        resultado.append("Total: ").append(union.size()).append(" estudiantes\n\n");
        
        for (String est : union) {
            resultado.append("• ").append(est).append("\n");
        }
        
        txtResultado.setText(resultado.toString());
    }
    
    /**
     * Operación 7: Intersección de conjuntos (A ∩ B)
     */
    private void operacionInterseccion() {
        Set<String> interseccion = new HashSet<>(conjuntoA);
        interseccion.retainAll(conjuntoB);
        
        StringBuilder resultado = new StringBuilder();
        resultado.append("=== INTERSECCIÓN (A ∩ B) ===\n");
        resultado.append("Estudiantes en AMBOS cursos\n\n");
        resultado.append("Total: ").append(interseccion.size()).append(" estudiantes\n\n");
        
        if (interseccion.isEmpty()) {
            resultado.append("No hay estudiantes inscritos en ambos cursos\n");
        } else {
            for (String est : interseccion) {
                resultado.append("• ").append(est).append("\n");
            }
        }
        
        txtResultado.setText(resultado.toString());
    }
    
    /**
     * Operación 8: Diferencia de conjuntos (A - B)
     */
    private void operacionDiferencia() {
        Set<String> diferencia = new HashSet<>(conjuntoA);
        diferencia.removeAll(conjuntoB);
        
        StringBuilder resultado = new StringBuilder();
        resultado.append("=== DIFERENCIA (A − B) ===\n");
        resultado.append("Estudiantes SOLO en Matemáticas (no en Programación)\n\n");
        resultado.append("Total: ").append(diferencia.size()).append(" estudiantes\n\n");
        
        if (diferencia.isEmpty()) {
            resultado.append("Todos los estudiantes de Matemáticas también están en Programación\n");
        } else {
            for (String est : diferencia) {
                resultado.append("• ").append(est).append("\n");
            }
        }
        
        txtResultado.setText(resultado.toString());
    }
    
    /**
     * Operación 9: Diferencia simétrica (A △ B)
     */
    private void operacionDiferenciaSimetrica() {
        Set<String> soloA = new HashSet<>(conjuntoA);
        soloA.removeAll(conjuntoB);
        
        Set<String> soloB = new HashSet<>(conjuntoB);
        soloB.removeAll(conjuntoA);
        
        Set<String> diferenciaSimetrica = new HashSet<>(soloA);
        diferenciaSimetrica.addAll(soloB);
        
        StringBuilder resultado = new StringBuilder();
        resultado.append("=== DIFERENCIA SIMÉTRICA (A △ B) ===\n");
        resultado.append("Estudiantes en UN SOLO curso (no en ambos)\n\n");
        resultado.append("Total: ").append(diferenciaSimetrica.size()).append(" estudiantes\n\n");
        
        if (!soloA.isEmpty()) {
            resultado.append("Solo en Matemáticas:\n");
            for (String est : soloA) {
                resultado.append("• ").append(est).append("\n");
            }
            resultado.append("\n");
        }
        
        if (!soloB.isEmpty()) {
            resultado.append("Solo en Programación:\n");
            for (String est : soloB) {
                resultado.append("• ").append(est).append("\n");
            }
        }
        
        txtResultado.setText(resultado.toString());
    }
    
    /**
     * Operación 10: Verificar si A es subconjunto de B
     */
    private void verificarSubconjunto() {
        boolean aSubconjuntoB = conjuntoB.containsAll(conjuntoA);
        boolean bSubconjuntoA = conjuntoA.containsAll(conjuntoB);
        
        StringBuilder resultado = new StringBuilder();
        resultado.append("=== VERIFICACIÓN DE SUBCONJUNTOS ===\n\n");
        
        resultado.append("¿A ⊆ B? (¿Todos de Matemáticas están en Programación?)\n");
        resultado.append(aSubconjuntoB ? "✓ SÍ" : "✗ NO").append("\n\n");
        
        resultado.append("¿B ⊆ A? (¿Todos de Programación están en Matemáticas?)\n");
        resultado.append(bSubconjuntoA ? "✓ SÍ" : "✗ NO").append("\n\n");
        
        if (aSubconjuntoB && bSubconjuntoA) {
            resultado.append("Los conjuntos son IGUALES (A = B)\n");
        } else if (aSubconjuntoB) {
            resultado.append("El conjunto A es subconjunto propio de B\n");
        } else if (bSubconjuntoA) {
            resultado.append("El conjunto B es subconjunto propio de A\n");
        } else {
            resultado.append("Ningún conjunto es subconjunto del otro\n");
        }
        
        txtResultado.setText(resultado.toString());
    }
    
    /**
     * Operación 11: Verificar si los conjuntos son disjuntos
     */
    private void verificarDisjuntos() {
        Set<String> interseccion = new HashSet<>(conjuntoA);
        interseccion.retainAll(conjuntoB);
        
        boolean sonDisjuntos = interseccion.isEmpty();
        
        StringBuilder resultado = new StringBuilder();
        resultado.append("=== VERIFICACIÓN DE DISJUNCIÓN ===\n\n");
        
        if (sonDisjuntos) {
            resultado.append("✓ Los conjuntos SON DISJUNTOS\n\n");
            resultado.append("No hay estudiantes inscritos en ambos cursos.\n");
            resultado.append("Los cursos no comparten estudiantes.\n");
        } else {
            resultado.append("✗ Los conjuntos NO SON DISJUNTOS\n\n");
            resultado.append("Hay ").append(interseccion.size()).append(" estudiante(s) en común:\n\n");
            for (String est : interseccion) {
                resultado.append("• ").append(est).append("\n");
            }
        }
        
        txtResultado.setText(resultado.toString());
    }
    
    /**
     * Actualiza la visualización de los conjuntos
     */
    private void actualizarVistas() {
        StringBuilder textoA = new StringBuilder();
        textoA.append("Total: ").append(conjuntoA.size()).append(" estudiantes\n\n");
        for (String est : conjuntoA) {
            textoA.append("• ").append(est).append("\n");
        }
        txtConjuntoA.setText(textoA.toString());
        
        StringBuilder textoB = new StringBuilder();
        textoB.append("Total: ").append(conjuntoB.size()).append(" estudiantes\n\n");
        for (String est : conjuntoB) {
            textoB.append("• ").append(est).append("\n");
        }
        txtConjuntoB.setText(textoB.toString());
    }
    
    /**
     * Limpia los campos del formulario
     */
    private void limpiarCampos() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtMatricula.setText("");
        txtCarrera.setText("");
        txtSemestre.setText("");
    }
    
    /**
     * Método principal para ejecutar la aplicación
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GestorConjuntos ventana = new GestorConjuntos();
            ventana.setVisible(true);
        });
    }
}
