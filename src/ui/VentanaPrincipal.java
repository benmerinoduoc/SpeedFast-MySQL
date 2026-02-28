package ui;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal(){
        setTitle("SpeedFast - Sistema de Gestion");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JButton btnRepartidores = new JButton("Gestion De Repartidores");
        JButton btnPedidos = new JButton("Gestion De Pedidos");
        JButton btnEntregas = new JButton("Gestion De Entregas");
        JButton btnSalir = new JButton("Salir");

        panel.add(btnRepartidores);
        panel.add(btnPedidos);
        panel.add(btnEntregas);
        panel.add(btnSalir);

        add(panel);

        //Abre ventana de repartidores
        btnRepartidores.addActionListener(e -> {
            VentanaGestionRepartidores v = new VentanaGestionRepartidores();
            v.setVisible(true);
        });

        //Abre ventana de pedidos
        btnPedidos.addActionListener(e -> {
            VentanaGestionPedidos v = new VentanaGestionPedidos();
            v.setVisible(true);
        });

        //Abre ventana de entregas
        btnEntregas.addActionListener(e -> {
            VentanaGestionEntregas v = new VentanaGestionEntregas();
            v.setVisible(true);
        });

        //Sale de la aplicacion
        btnSalir.addActionListener(e -> System.exit(0));
    }
}