package models;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import javax.swing.table.DefaultTableModel;
import javax.swing.ListSelectionModel;

import java.awt.BorderLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.FlowLayout;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Logistica extends JFrame implements ActionListener {

    private Envio[] envios;
    private int contadorEnvios;

    private JTextField txtNumero;
    private JTextField txtCliente;
    private JTextField txtPeso;
    private JTextField txtDistancia;
    private JComboBox<String> cmbTipo;
    private JButton btnGuardar;
    private JButton btnCancelar;
    private JButton btnAgregar;
    private JButton btnRetirar;
    private JTable tblEnvios;
    private DefaultTableModel modeloTabla;

    public Logistica() {
        super("Operador Logístico");
        envios = new Envio[100];
        contadorEnvios = 0;
        inicializarUI();
    }

    private void inicializarUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));
        setResizable(false);

        // Panel superior con iconos
        JPanel panelIconos = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        btnAgregar = new JButton();
        btnRetirar = new JButton();

        try {
            ImageIcon iconAgregar = new ImageIcon(getClass().getResource("/assets/agregar.png"));
            Image imgAgregar = iconAgregar.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            btnAgregar.setIcon(new ImageIcon(imgAgregar));
        } catch (Exception e) {
            btnAgregar.setText("Agregar");
        }

        try {
            ImageIcon iconRetirar = new ImageIcon(getClass().getResource("/assets/retirar.png"));
            Image imgRetirar = iconRetirar.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            btnRetirar.setIcon(new ImageIcon(imgRetirar));
        } catch (Exception e) {
            btnRetirar.setText("Retirar");
        }

        btnAgregar.setPreferredSize(new Dimension(60, 60));
        btnRetirar.setPreferredSize(new Dimension(60, 60));
        btnAgregar.setToolTipText("Agregar envío");
        btnRetirar.setToolTipText("Retirar envío");
        btnAgregar.addActionListener(this);
        btnRetirar.addActionListener(this);

        panelIconos.add(btnAgregar);
        panelIconos.add(btnRetirar);

        // Panel formulario
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(3, 5, 3, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Fila 1: Número y Tipo
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelFormulario.add(new JLabel("Número"), gbc);
        gbc.gridx = 1;
        txtNumero = new JTextField(10);
        panelFormulario.add(txtNumero, gbc);

        gbc.gridx = 2;
        panelFormulario.add(new JLabel("Tipo"), gbc);
        gbc.gridx = 3;
        cmbTipo = new JComboBox<String>(new String[] { "Terrestre", "Aéreo", "Marítimo" });
        panelFormulario.add(cmbTipo, gbc);

        // Fila 2: Cliente y Distancia
        gbc.gridx = 0;
        gbc.gridy = 1;
        panelFormulario.add(new JLabel("Cliente"), gbc);
        gbc.gridx = 1;
        txtCliente = new JTextField(10);
        panelFormulario.add(txtCliente, gbc);

        gbc.gridx = 2;
        panelFormulario.add(new JLabel("Distancia en Km"), gbc);
        gbc.gridx = 3;
        txtDistancia = new JTextField(10);
        panelFormulario.add(txtDistancia, gbc);

        // Fila 3: Peso
        gbc.gridx = 0;
        gbc.gridy = 2;
        panelFormulario.add(new JLabel("Peso"), gbc);
        gbc.gridx = 1;
        txtPeso = new JTextField(10);
        panelFormulario.add(txtPeso, gbc);

        // Fila 4: Botones Guardar y Cancelar
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");
        btnGuardar.addActionListener(this);
        btnCancelar.addActionListener(this);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 4;
        panelFormulario.add(panelBotones, gbc);
        gbc.gridwidth = 1;

        // Inicialmente el formulario está oculto
        panelFormulario.setVisible(false);

        // Panel central que contiene iconos y formulario
        JPanel panelCentral = new JPanel(new BorderLayout());
        panelCentral.add(panelIconos, BorderLayout.NORTH);
        panelCentral.add(panelFormulario, BorderLayout.CENTER);

        // Tabla de envíos
        String[] columnas = { "Tipo", "Código", "Cliente", "Peso", "Distancia", "Costo" };
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblEnvios = new JTable(modeloTabla);
        tblEnvios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(tblEnvios);
        scrollPane.setPreferredSize(new Dimension(500, 150));

        add(panelCentral, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Guardar referencia al panel formulario para mostrar/ocultar
        panelFormulario.setName("panelFormulario");

        pack();
        setSize(520, 400);
        setLocationRelativeTo(null);
    }

    private JPanel getPanelFormulario() {
        JPanel panelCentral = (JPanel) getContentPane().getComponent(0);
        return (JPanel) panelCentral.getComponent(1);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAgregar) {
            accionAgregar();
        } else if (e.getSource() == btnRetirar) {
            accionRetirar();
        } else if (e.getSource() == btnGuardar) {
            accionGuardar();
        } else if (e.getSource() == btnCancelar) {
            accionCancelar();
        }
    }

    private void accionAgregar() {
        JPanel panelFormulario = getPanelFormulario();
        panelFormulario.setVisible(true);
        limpiarFormulario();
        pack();
        setSize(520, 400);
    }

    private void accionRetirar() {
        int filaSeleccionada = tblEnvios.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un envío de la tabla para retirarlo.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de que desea retirar este envío?",
                "Confirmar retiro", JOptionPane.YES_NO_OPTION);

        if (confirmacion == JOptionPane.YES_OPTION) {
            for (int i = filaSeleccionada; i < contadorEnvios - 1; i++) {
                envios[i] = envios[i + 1];
            }
            envios[contadorEnvios - 1] = null;
            contadorEnvios--;
            actualizarTabla();
        }
    }

    private void accionGuardar() {
        /*
         * String numero = txtNumero.getText().trim();
         * String cliente = txtCliente.getText().trim();
         * String pesoStr = txtPeso.getText().trim();
         * String distanciaStr = txtDistancia.getText().trim();
         */

        String numero = txtNumero.getText();
        String cliente = txtCliente.getText();
        String pesoStr = txtPeso.getText();
        String distanciaStr = txtDistancia.getText();

        if (numero.isEmpty() || cliente.isEmpty() || pesoStr.isEmpty() || distanciaStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Todos los campos son obligatorios.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double peso;
        double distancia;
        try {
            peso = Double.parseDouble(pesoStr);
            distancia = Double.parseDouble(distanciaStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Peso y Distancia deben ser valores numéricos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (peso <= 0 || distancia <= 0) {
            JOptionPane.showMessageDialog(this,
                    "Peso y Distancia deben ser mayores a cero.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String tipoSeleccionado = (String) cmbTipo.getSelectedItem();
        Envio nuevoEnvio;

        if (tipoSeleccionado.equals("Terrestre")) {
            nuevoEnvio = new Terrestre(numero, cliente, peso, distancia);
        } else if (tipoSeleccionado.equals("Aéreo")) {
            nuevoEnvio = new Aereo(numero, cliente, peso, distancia);
        } else {
            nuevoEnvio = new Maritimo(numero, cliente, peso, distancia);
        }

        envios[contadorEnvios] = nuevoEnvio;
        contadorEnvios++;
        actualizarTabla();

        JPanel panelFormulario = getPanelFormulario();
        panelFormulario.setVisible(false);
        limpiarFormulario();
    }

    private void accionCancelar() {
        JPanel panelFormulario = getPanelFormulario();
        panelFormulario.setVisible(false);
        limpiarFormulario();
    }

    private void limpiarFormulario() {
        txtNumero.setText("");
        txtCliente.setText("");
        txtPeso.setText("");
        txtDistancia.setText("");
        cmbTipo.setSelectedIndex(0);
    }

    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (int i = 0; i < contadorEnvios; i++) {
            String tipo;
            if (envios[i] instanceof Terrestre) {
                tipo = "Terrestre";
            } else if (envios[i] instanceof Aereo) {
                tipo = "Aéreo";
            } else {
                tipo = "Marítimo";
            }

            Object[] fila = {
                    tipo,
                    envios[i].getCodigo(),
                    envios[i].getCliente(),
                    String.format("%.1f", envios[i].getPeso()),
                    String.format("%.1f", envios[i].getDistancia()),
                    String.format("%.1f", envios[i].calcularTarifa())
            };
            modeloTabla.addRow(fila);
        }
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Logistica app = new Logistica();
                app.setVisible(true);
            }
        });
    }
}
