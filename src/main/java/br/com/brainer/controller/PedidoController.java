package br.com.brainer.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import br.com.brainer.model.Cliente;
import br.com.brainer.model.Pedido;
import br.com.brainer.model.Produto;
import br.com.brainer.repository.ClienteRepository;
import br.com.brainer.repository.PedidoRepository;
import br.com.brainer.repository.ProdutoRepository;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoController(
            PedidoRepository pedidoRepository,
            ClienteRepository clienteRepository,
            ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    @Transactional
    public ResponseEntity<Pedido> criar(@Valid @RequestBody Pedido pedidoRequest) {
        Cliente cliente = buscarCliente(pedidoRequest.getClienteId());
        Produto produto = buscarProduto(pedidoRequest.getProdutoId());

        Pedido novoPedido = new Pedido(cliente, produto, pedidoRequest.getQuantidade());
        Pedido salvo = pedidoRepository.save(novoPedido);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(salvo.getId())
                .toUri();

        return ResponseEntity.created(location).body(salvo);
    }

    @GetMapping
    public ResponseEntity<List<Pedido>> listarTodos() {
        return ResponseEntity.ok(pedidoRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(buscarOuLancar404(id));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<Pedido> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Pedido pedidoRequest) {

        Pedido existente = buscarOuLancar404(id);

        Cliente cliente = buscarCliente(pedidoRequest.getClienteId());
        Produto produto = buscarProduto(pedidoRequest.getProdutoId());

        existente.setCliente(cliente);
        existente.setProduto(produto);
        existente.setQuantidade(pedidoRequest.getQuantidade());

        return ResponseEntity.ok(pedidoRepository.save(existente));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!pedidoRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Pedido não encontrado: " + id);
        }

        pedidoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private Pedido buscarOuLancar404(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Pedido não encontrado: " + id));
    }

    private Cliente buscarCliente(Long clienteId) {
        if (clienteId == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "O clienteId é obrigatório");
        }
        return clienteRepository.findById(clienteId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Cliente não encontrado: " + clienteId));
    }

    private Produto buscarProduto(Long produtoId) {
        if (produtoId == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "O produtoId é obrigatório");
        }
        return produtoRepository.findById(produtoId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Produto não encontrado: " + produtoId));
    }
}
