package tp2.vista;

import tp2.controlador.Controlador;
import tp2.modelo.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Set;

/**
 * Interfaz gráfica de usuario (GUI) para la aplicación de agrupación de usuarios.
 * Implementa la interfaz Vista usando Swing.
 */
public class VentanaPrincipal extends JFrame implements Vista {
    private final Controlador controlador;
    
    // Componentes de la interfaz
    private JTextField campoNombre;
    private JSpinner spinnerTango;
    private JSpinner spinnerFolclore;
    private JSpinner spinnerRock;
    private JSpinner spinnerUrbano;
    private JList<String> listaUsuarios;
    private DefaultListModel<String> modeloLista;
    private JTextArea areaGrupos;
    
    public VentanaPrincipal(Controlador controlador) {
        this.controlador = controlador;
        this.controlador.setVista(this);
        inicializarComponentes();
        configurarVentana();
    }
    
    private void inicializarComponentes() {
        getContentPane().setLayout(new BorderLayout(10, 10));
        ((JPanel) getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Panel superior: Formulario para agregar usuarios
        JPanel panelFormulario = crearPanelFormulario();
        
        // Panel central: Lista de usuarios
        JPanel panelLista = crearPanelLista();
        
        // Panel inferior: Área de grupos
        JPanel panelGrupos = crearPanelGrupos();
        
        // Panel de botones
        JPanel panelBotones = crearPanelBotones();
        
        // Agregar componentes a la ventana
        getContentPane().add(panelFormulario, BorderLayout.NORTH);
        getContentPane().add(panelLista, BorderLayout.CENTER);
        getContentPane().add(panelGrupos, BorderLayout.SOUTH);
        getContentPane().add(panelBotones, BorderLayout.EAST);
    }
    
    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Agregar Usuario"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Nombre
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        campoNombre = new JTextField(15);
        panel.add(campoNombre, gbc);
        
        // Tango
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Tango (1-5):"), gbc);
        gbc.gridx = 1;
        spinnerTango = crearSpinner();
        panel.add(spinnerTango, gbc);
        
        // Folclore
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Folclore (1-5):"), gbc);
        gbc.gridx = 1;
        spinnerFolclore = crearSpinner();
        panel.add(spinnerFolclore, gbc);
        
        // Rock
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Rock (1-5):"), gbc);
        gbc.gridx = 1;
        spinnerRock = crearSpinner();
        panel.add(spinnerRock, gbc);
        
        // Urbano
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Urbano (1-5):"), gbc);
        gbc.gridx = 1;
        spinnerUrbano = crearSpinner();
        panel.add(spinnerUrbano, gbc);
        
        return panel;
    }
    
    private JSpinner crearSpinner() {
        SpinnerNumberModel model = new SpinnerNumberModel(1, 1, 5, 1);
        return new JSpinner(model);
    }
    
    private JPanel crearPanelLista() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Usuarios Registrados"));
        
        modeloLista = new DefaultListModel<>();
        listaUsuarios = new JList<>(modeloLista);
        listaUsuarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(listaUsuarios);
        scrollPane.setPreferredSize(new Dimension(300, 200));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel crearPanelGrupos() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Grupos Resultantes"));
        
        areaGrupos = new JTextArea(8, 30);
        areaGrupos.setEditable(false);
        areaGrupos.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(areaGrupos);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        JButton btnAgregar = new JButton("Agregar Usuario");
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarUsuario();
            }
        });
        
        JButton btnAgrupar = new JButton("Agrupar");
        btnAgrupar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controlador.agruparUsuarios();
            }
        });
        
        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controlador.limpiarUsuarios();
            }
        });
        
        panel.add(btnAgregar);
        panel.add(Box.createVerticalStrut(10));
        panel.add(btnAgrupar);
        panel.add(Box.createVerticalStrut(10));
        panel.add(btnLimpiar);
        
        return panel;
    }
    
    private void agregarUsuario() {
        String nombre = campoNombre.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            int tango = (Integer) spinnerTango.getValue();
            int folclore = (Integer) spinnerFolclore.getValue();
            int rock = (Integer) spinnerRock.getValue();
            int urbano = (Integer) spinnerUrbano.getValue();
            
            Usuario usuario = new Usuario(nombre, tango, folclore, rock, urbano);
            controlador.agregarUsuario(usuario);
            
            // Limpiar formulario
            campoNombre.setText("");
            spinnerTango.setValue(1);
            spinnerFolclore.setValue(1);
            spinnerRock.setValue(1);
            spinnerUrbano.setValue(1);
            
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), 
                "Error de validación", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void configurarVentana() {
        setTitle("TP2 - Descubriendo Afinidades Musicales");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 600);
        setLocationRelativeTo(null);
        setResizable(true);
    }
    
    @Override
    public void iniciar() {
        SwingUtilities.invokeLater(() -> {
            setVisible(true);
        });
    }
    
    @Override
    public void actualizarListaUsuarios() {
        SwingUtilities.invokeLater(() -> {
            modeloLista.clear();
            for (Usuario usuario : controlador.obtenerUsuarios()) {
                String texto = String.format("%s - T:%d F:%d R:%d U:%d",
                    usuario.getNombre(),
                    usuario.getTango(),
                    usuario.getFolclore(),
                    usuario.getRock(),
                    usuario.getUrbano());
                modeloLista.addElement(texto);
            }
        });
    }
    
    @Override
    public void mostrarGrupos(List<Set<Usuario>> grupos) {
        SwingUtilities.invokeLater(() -> {
            StringBuilder texto = new StringBuilder();
            if (grupos.isEmpty()) {
                texto.append("No hay grupos para mostrar.\n");
            } else {
                for (int i = 0; i < grupos.size(); i++) {
                    texto.append("Grupo ").append(i + 1).append(":\n");
                    for (Usuario usuario : grupos.get(i)) {
                        texto.append("  - ").append(usuario.getNombre()).append("\n");
                    }
                    texto.append("\n");
                }
            }
            areaGrupos.setText(texto.toString());
        });
    }
}

