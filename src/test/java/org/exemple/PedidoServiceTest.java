//Imports
package org.exemple;

import org.example.PedidoService;
import org.example.ProdutoRepository;
import org.junit.Assert;
import org.junit.Test;


public class PedidoServiceTest {
    @Test
        //Anotation
    public void deveCalcularTotalComMockManual(){

        ProdutoRepository mock = new ProdutoRepository() {
            @Override
            public double buscarpreco(int produtoId) {
                return 10;
            }

        };

        PedidoService service = new PedidoService(mock);

        double resultado = service.calcularTotal(1,3);

        Assert.assertEquals(30,resultado, 0.1);


    }
}
