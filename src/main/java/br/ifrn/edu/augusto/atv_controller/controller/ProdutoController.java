package br.ifrn.edu.augusto.atv_controller.controller;
import br.ifrn.edu.augusto.atv_controller.models.Produto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private ArrayList<Produto> produtos = new ArrayList<>();

    @GetMapping("")
    public ResponseEntity<List<Produto>> getProdutos() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(produtos);
    }

    @PostMapping("")
    public ResponseEntity<Produto> salvarProduto(@RequestBody Produto produto){
        produtos.add(produto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(produto);
    }

    @PutMapping("/{id}")
    public ResponseEntity <Produto> atualizarProduto(@PathVariable int id, @RequestBody Produto produto){
        for (Produto p : produtos) {
            if (p.getId() == id) {
                p.setNome(produto.getNome());
                p.setPreco(produto.getPreco());
                p.setQuantidade(produto.getQuantidade());
                return ResponseEntity.ok().body(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity <Void> deletarProduto(@PathVariable int id){
        for (Produto p : produtos) {
            if (p.getId() == id) {
                produtos.remove(p);
                return ResponseEntity.noContent().build();
            }
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity <Produto> buscarPorId(@PathVariable int id){
        for(Produto produto : produtos){
            if (produto.getId() == id) {
                return ResponseEntity.ok().body(produto);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    public ResponseEntity <List<Produto>> buscarPorNome(@RequestParam String nome){
        List<Produto> resultados = new ArrayList<>();
        for(Produto produto : produtos){
            if (produto.getNome().toLowerCase().contains(nome.toLowerCase())){
                resultados.add(produto);
            }
        }
        if (resultados.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(resultados);
    }

}
