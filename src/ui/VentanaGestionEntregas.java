package ui;

import dao.EntregaDAO;
import dao.PedidoDAO;
import dao.RepartidorDAO;
import model.Entrega;
import model.Pedido;
import model.Repartidor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class VentanaGestionEntregas extends JFrame {

    private EntregaDAO daoEntrega = new EntregaDAO();
    private PedidoDAO daoPedido = new PedidoDAO();
    private RepartidorDAO daoRepartidor = new RepartidorDAO();

    private JTable tabla;
    private DefaultTableModel modelo;

    private JComboBox<String> cmbPedido;
    private JComboBox<String> cmbRepartidor;

    public VentanaGestionEntregas(){
        setTitle("Gestion De Entregas");
        setSize(700,400);
        setLocationRelativeTo(null);

        modelo = new DefaultTableModel(new String[]{"ID","Pedido","Repartidor","Fecha","Hora"},0);
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        cmbPedido = new JComboBox<>();
        cmbRepartidor = new JComboBox<>();
        JButton btnAsignar = new JButton("Asignar Entrega");
        JButton btnEliminar = new JButton("Eliminar");

        JPanel panel = new JPanel(new GridLayout(3,2,10,10));
        panel.add(new JLabel("Pedido:")); panel.add(cmbPedido);
        panel.add(new JLabel("Repartidor:")); panel.add(cmbRepartidor);
        panel.add(btnAsignar); panel.add(btnEliminar);

        add(scroll, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        refrescarCombos();
        refrescarTabla();

        //Asigna entrega
        btnAsignar.addActionListener(e -> {
            if(cmbPedido.getSelectedIndex()==-1 || cmbRepartidor.getSelectedIndex()==-1){
                JOptionPane.showMessageDialog(this,"Seleccione pedido y repartidor");
                return;
            }
            int idPedido = Integer.parseInt(cmbPedido.getSelectedItem().toString().split(" - ")[0]);
            int idRepartidor = Integer.parseInt(cmbRepartidor.getSelectedItem().toString().split(" - ")[0]);
            Date fecha = Date.valueOf(LocalDate.now());
            Time hora = Time.valueOf(LocalTime.now().withSecond(0).withNano(0));

            //Crea entrega
            daoEntrega.create(new Entrega(idPedido,idRepartidor,fecha,hora));

            //Cambia el estado del pedido a EN_REPARTO
            List<Pedido> pedidos = daoPedido.readAll();
            for(Pedido p : pedidos){
                if(p.getId()==idPedido){
                    p.setEstado("EN_REPARTO");
                    daoPedido.update(p);
                    break;
                }
            }

            refrescarCombos();
            refrescarTabla();
        });

        //Elimina entrega
        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if(fila!=-1){
                int id = (int) modelo.getValueAt(fila,0);
                daoEntrega.delete(id);
                refrescarTabla();
                refrescarCombos();
            } else JOptionPane.showMessageDialog(this,"Seleccione una entrega");
        });
    }

    //Refresca la tabla de entregas
    private void refrescarTabla(){
        modelo.setRowCount(0);
        List<Entrega> lista = daoEntrega.readAll();
        for(Entrega e : lista){
            String nomPedido="", nomRepartidor="";
            for(Pedido p : daoPedido.readAll()){
                if(p.getId()==e.getIdPedido()) nomPedido = p.getDireccion();
            }
            for(Repartidor r : daoRepartidor.readAll()){
                if(r.getId()==e.getIdRepartidor()) nomRepartidor = r.getNombre();
            }
            modelo.addRow(new Object[]{e.getId(), nomPedido, nomRepartidor, e.getFecha(), e.getHora()});
        }
    }

    //Refresca combos de pedidos y repartidores
    private void refrescarCombos(){
        cmbPedido.removeAllItems();
        for(Pedido p : daoPedido.readAll()){
            if(p.getEstado().equals("PENDIENTE"))
                cmbPedido.addItem(p.getId()+" - "+p.getDireccion());
        }

        cmbRepartidor.removeAllItems();
        for(Repartidor r : daoRepartidor.readAll()){
            cmbRepartidor.addItem(r.getId()+" - "+r.getNombre());
        }
    }
}