package model;

import dao.EntregaDAO;
import dao.PedidoDAO;
import dao.RepartidorDAO;
import service.ZonaDeCarga;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.concurrent.ThreadLocalRandom;

public class Repartidor implements Runnable {

    private final String nombre;
    private final ZonaDeCarga zonaDeCarga;

    private final PedidoDAO pedidoDAO = new PedidoDAO();
    private final EntregaDAO entregaDAO = new EntregaDAO();
    private final RepartidorDAO repartidorDAO = new RepartidorDAO();

    public Repartidor(String nombre, ZonaDeCarga zonaDeCarga) {
        this.nombre = nombre;
        this.zonaDeCarga = zonaDeCarga;
    }

    @Override
    public void run() {
        int idRepartidor = repartidorDAO.obtenerOcrearPorNombre(nombre);

        while (true) {
            Pedido pedido = zonaDeCarga.retirarPedido();
            if (pedido == null) break;

            pedidoDAO.actualizarEstado(pedido.getId(), EstadoPedido.EN_REPARTO);

            simularEntrega();

            pedidoDAO.actualizarEstado(pedido.getId(), EstadoPedido.ENTREGADO);

            Entrega entrega = new Entrega(
                    pedido.getId(),
                    idRepartidor,
                    LocalDate.now(),
                    LocalTime.now().withNano(0)
            );
            entregaDAO.guardar(entrega);
        }
    }

    private void simularEntrega() {
        try {
            int ms = ThreadLocalRandom.current().nextInt(1200, 3001);
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}