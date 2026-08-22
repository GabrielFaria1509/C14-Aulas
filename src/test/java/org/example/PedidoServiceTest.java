//Imports
package org.example;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;


@RunWith(MockitoJUnitRunner.class)
public class PedidoServiceTest {

    @Mock //Anotação para mockito usar mock automatizado
    ProdutoRepository repository;

    @Test  //Anotation para testes
    public void deveCalcularTotalComMockManual() {


        //ProdutoRepository mock = new ProdutoRepository() {
        // @Override
        // public double buscarpreco(int produtoId) {
        // return 10;
        //}

        //};

        //PedidoService service = new PedidoService(mock);

        Mockito.when(repository.buscarpreco(1)).thenReturn(10.0);

        PedidoService service = new PedidoService(repository);

        double resultant = service.calcularTotal(1, 3);

        Assert.assertEquals(30, resultant, 0.1);
    }
}

