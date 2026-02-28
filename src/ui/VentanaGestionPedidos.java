package ui;

import dao.PedidoDAO;
import model.Pedido;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaGestionPedidos extends JFrame {

    private PedidoDAO dao = new PedidoDAO();
    private JTable tabla;
    private DefaultTableModel modelo;

    public VentanaGestionPedidos(){
        setTitle("Gestion De Pedidos");
        setSize(600,400);
        setLocationRelativeTo(null);

        modelo = new DefaultTableModel(new String[]{"ID","Direccion","Tipo","Estado"},0);
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        JPanel panel = new JPanel(new GridLayout(5,2,10,10));
        JTextField txtDireccion = new JTextField();
        JComboBox<String> cmbTipo = new JComboBox<>(new String[]{"COMIDA","ENCOMIENDA","EXPRESS"});
        JComboBox<String> cmbEstado = new JComboBox<>(new String[]{"PENDIENTE","EN_REPARTO","ENTREGADO"});
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");

        panel.add(new JLabel("Direccion:")); panel.add(txtDireccion);
        panel.add(new JLabel("Tipo:")); panel.add(cmbTipo);
        panel.add(new JLabel("Estado:")); panel.add(cmbEstado);
        panel.add(btnAgregar); panel.add(btnEditar);
        panel.add(btnEliminar);

        add(scroll, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        refrescarTabla();

        //Agrega un pedido
        btnAgregar.addActionListener(e -> {
            String direccion = txtDireccion.getText();
            String tipo = (String) cmbTipo.getSelectedItem();
            String estado = (String) cmbEstado.getSelectedItem();
            if(!direccion.isEmpty()){
                dao.create(new Pedido(direccion,tipo,estado));
                refrescarTabla();
            } else JOptionPane.showMessageDialog(this,"Ingrese direccion");
        });

        //Edita el pedido
        btnEditar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if(fila!=-1){
                int id = (int) modelo.getValueAt(fila,0);
                String direccion = txtDireccion.getText();
                String tipo = (String) cmbTipo.getSelectedItem();
                String estado = (String) cmbEstado.getSelectedItem();
                dao.update(new Pedido(id,direccion,tipo,estado));
                refrescarTabla();
            } else JOptionPane.showMessageDialog(this,"Seleccione un pedido");
        });

        //Elimina el pedido
        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if(fila!=-1){
                int id = (int) modelo.getValueAt(fila,0);
                dao.delete(id);
                refrescarTabla();
            } else JOptionPane.showMessageDialog(this,"Seleccione un pedido");
        });
    }

    //Refresca la tabla
    private void refrescarTabla(){
        modelo.setRowCount(0);
        List<Pedido> lista = dao.readAll();
        for(Pedido p: lista){
            modelo.addRow(new Object[]{p.getId(),p.getDireccion(),p.getTipo(),p.getEstado()});
        }
    }
}