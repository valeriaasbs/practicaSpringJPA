package com.example.demo.pedido;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Pedido;
import com.example.demo.repo.PedidoRepository;

@RestController
public class PedidoController {
    private final PedidoRepository repo;

    public PedidoController(PedidoRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/pedidos")
    public List<Pedido> findAllPedidos() {
        return repo.findAll();
    }

    @PostMapping("/pedidos")
    public Pedido addPedido(@RequestBody Pedido pedido) {
        return repo.save(pedido);
    }
}