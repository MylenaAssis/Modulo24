package br.com.mylena.modulo24.service;

import br.com.mylena.modulo24.dao.ClienteDao;
import br.com.mylena.modulo24.mocks.ClienteDaoMock;
import br.com.mylena.modulo24.dao.IClienteDao;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ClienteServiceTest {

    @Test
    public void salvarTest() {
        ClienteDaoMock mockDao = new ClienteDaoMock();
        ClienteService cliente = new ClienteService(mockDao);
        String retorno = cliente.salvar();
        Assertions.assertEquals("Sucesso", retorno);
    }

    @Test
    public void esperadoErroSalvarTest() {
        IClienteDao mockDao = new ClienteDao();
        ClienteService service = new ClienteService(mockDao);
        Assertions.assertThrows(UnsupportedOperationException.class, () -> {
            service.salvar();
        });
    }

    @Test
    public void buscarTest() {
        ClienteDaoMock mockDao = new ClienteDaoMock();
        ClienteService cliente = new ClienteService(mockDao);
        String retorno = cliente.buscar();
        Assertions.assertEquals("Sucesso", retorno);
    }

    @Test
    public void excluirTest() {
        ClienteDaoMock mockDao = new ClienteDaoMock();
        ClienteService cliente = new ClienteService(mockDao);
        String retorno = cliente.excluir();
        Assertions.assertEquals("Sucesso", retorno);
    }

    @Test
    public void atualizarTest() {
        ClienteDaoMock mockDao = new ClienteDaoMock();
        ClienteService cliente = new ClienteService(mockDao);
        String retorno = cliente.atualizar();
        Assertions.assertEquals("Sucesso", retorno);
    }
}
