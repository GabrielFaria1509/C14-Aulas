package org.example;

public class PedidoService{
    private ProdutoRepository repository; //Instanciação

        //Construtor
        public PedidoService(ProdutoRepository repository){
            this.repository = repository;
        }

        public double calcularTotal(int produtoId,int quantidade){
            double preco = repository.buscarpreco(produtoId);
            return  preco*quantidade;
        }

}
