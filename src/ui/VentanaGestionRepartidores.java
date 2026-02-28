package ui;

import dao.RepartidorDAO;
import model.Repartidor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaGestionRepartidores extends JFrame {

    private RepartidorDAO dao = new RepartidorDAO();
    private JTable tabla;
    private DefaultTableModel modelo;

    public VentanaGestionRepartidores(){
        setTitle("Gestion De Repartidores");
        setSize(500,400);
        setLocationRelativeTo(null);

        modelo = new DefaultTableModel(new String[]{"ID","Nombre"},0);
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        JPanel panel = new JPanel(new GridLayout(2,2,10,10));
        JTextField txtNombre = new JTextField();
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");

        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);
        panel.add(btnAgregar);
        panel.add(btnEditar);
        panel.add(btnEliminar);

        add(scroll, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        refrescarTabla();

        //Agrega un repartidor
        btnAgregar.addActionListener(e -> {
            String nombre = txtNombre.getText();
            if(!nombre.isEmpty()){
                dao.create(new Repartidor(nombre));
                refrescarTabla();
            } else JOptionPane.showMessageDialog(this,"Ingrese un nombre");
        });

        //Edita un repartidor
        btnEditar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if(fila!=-1){
                int id = (int) modelo.getValueAt(fila,0);
                String nombre = txtNombre.getText();
                dao.update(new Repartidor(id,nombre));
                refrescarTabla();
            } else JOptionPane.showMessageDialog(this,"Seleccione un repartidor");
        });

        //Elimina un repartidor
        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if(fila!=-1){
                int id = (int) modelo.getValueAt(fila,0);
                dao.delete(id);
                refrescarTabla();
            } else JOptionPane.showMessageDialog(this,"Seleccione un repartidor");
        });
    }

    //Refresca la tabla
    private void refrescarTabla(){
        modelo.setRowCount(0);
        List<Repartidor> lista = dao.readAll();
        for(Repartidor r: lista){
            modelo.addRow(new Object[]{r.getId(),r.getNombre()});
        }
    }
}