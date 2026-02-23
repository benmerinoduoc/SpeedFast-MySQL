package ui;

import dao.RepartidorDAO;
import model.RepartidorBD;

import javax.swing.*;
import java.awt.*;

public class VentanaRegistroRepartidor extends JFrame {

    private final JTextField txtNombre = new JTextField();
    private final RepartidorDAO repartidorDAO = new RepartidorDAO();

    public VentanaRegistroRepartidor() {
        setTitle("Registrar repartidor");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setSize(380, 160);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(1, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        form.add(new JLabel("Nombre:"));
        form.add(txtNombre);

        JButton btnGuardar = new JButton("Guardar");
        JPanel abajo = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        abajo.add(btnGuardar);

        add(form, BorderLayout.CENTER);
        add(abajo, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> guardar());
    }

    private void guardar() {
        String nombre = txtNombre.getText() == null ? "" : txtNombre.getText().trim();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa el nombre.", "Validacion", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            RepartidorBD r = new RepartidorBD(nombre);
            repartidorDAO.guardar(r);
            JOptionPane.showMessageDialog(this, "Repartidor registrado correctamente.");
            dispose();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "Error guardando repartidor.", "BD", JOptionPane.ERROR_MESSAGE);
        }
    }
}