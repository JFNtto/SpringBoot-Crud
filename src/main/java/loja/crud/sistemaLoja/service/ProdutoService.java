package loja.crud.sistemaLoja.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import loja.crud.sistemaLoja.model.Produto;
import loja.crud.sistemaLoja.repository.ProdutoRepository;

@Service
public class ProdutoService {
    private ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository){
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> listarTodosProdutos(){
        return produtoRepository.findAll();
    }

    public Optional<Produto> procurarPorID(Long id){
        return produtoRepository.findById(id);
    }

    public Produto saveProduto(Produto produto){
        return produtoRepository.save(produto);
    }

    public void deletarProduto(Long id){
        produtoRepository.deleteById(id);
    }

    public Produto atualizaProduto(Long id, Produto produtoAtualizado){
        Optional<Produto> resultadoBusca = procurarPorID(id);   
        if(resultadoBusca.isPresent()){
            Produto prod = resultadoBusca.get();
            prod.setNome(produtoAtualizado.getNome());
            prod.setPreco(produtoAtualizado.getPreco());
            prod.setDescricao(produtoAtualizado.getDescricao());
            prod.setQuantidade(produtoAtualizado.getQuantidade());
            return produtoRepository.save(prod);       
        }else {
            throw new RuntimeException("Não encontrado produtp com id: " + "id");
        }
    }

}
