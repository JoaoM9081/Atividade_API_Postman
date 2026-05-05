package teste.postman.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import teste.postman.api.dto.Produto;

@RestController
public class ProdutoController {

    private final List<Produto> produtos = List.of(
            new Produto(1L, "Camiseta", "vestuario"),
            new Produto(2L, "Calca", "vestuario"),
            new Produto(3L, "Tenis", "vestuario"),
            new Produto(4L, "Notebook", "eletronicos"),
            new Produto(5L, "Mouse", "eletronicos"));

    @GetMapping("/produtos")
    public List<Produto> listar(@RequestParam(required = false) String categoria) {
        if (categoria == null || categoria.isBlank()) {
            return produtos;
        }

        return produtos.stream()
                .filter(produto -> produto.categoria().equalsIgnoreCase(categoria))
                .toList();
    }
}
