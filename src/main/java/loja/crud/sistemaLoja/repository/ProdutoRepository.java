package loja.crud.sistemaLoja.repository;

import org.springframework.stereotype.Repository;

import loja.crud.sistemaLoja.model.Produto;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long>{

}
