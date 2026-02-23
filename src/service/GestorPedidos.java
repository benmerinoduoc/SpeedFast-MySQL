package service;

import dao.PedidoDAO;
import model.EstadoPedido;
import model.Pedido;
import model.Repartidor;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GestorPedidos {

    private final PedidoDAO pedidoDAO = new PedidoDAO();

    private final ZonaDeCarga zona = new ZonaDeCarga();
    private ExecutorService executor;
    private boolean entregasIniciadas;

    public void agregarPedido(Pedido p) {
        if (p == null) return;
        if (p.getEstado() == null) {
            p.setEstado(EstadoPedido.PENDIENTE);
        }
        pedidoDAO.guardar(p);
    }

    public boolean existeId(int id) {
        return pedidoDAO.existeId(id);
    }

    public List<Pedido> obtenerPedidosSnapshot() {
        return pedidoDAO.listarTodos();
    }

    public void iniciarEntregas() {
        if (entregasIniciadas) return;
        List<Pedido> snapshot = obtenerPedidosSnapshot();
        for (Pedido p : snapshot) {
            if (p.getEstado() == EstadoPedido.PENDIENTE) {
                zona.agregarPedido(p);
            }
        }

        entregasIniciadas = true;
        executor = Executors.newFixedThreadPool(3);
        executor.execute(new Repartidor("Chupete Suazo", zona));
        executor.execute(new Repartidor("Mago Valdivia", zona));
        executor.execute(new Repartidor("Chino Rios", zona));

        executor.shutdown();
    }
}