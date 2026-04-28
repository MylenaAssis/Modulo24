package br.com.mylena.modulo24.service;

import br.com.mylena.modulo24.dao.ContratoDao;
import br.com.mylena.modulo24.dao.IContratoDao;
import br.com.mylena.modulo24.mocks.ClienteDaoMock;
import br.com.mylena.modulo24.mocks.ContratoDaoMock;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ContratoServiceTest {

    @Test
    public void salvarTest() {
        IContratoDao contratoDaoMock = new ContratoDaoMock();
        ContratoService service = new ContratoService(contratoDaoMock);
        String retorno = service.salvar();
        Assertions.assertEquals("Sucesso", retorno);
    }

    @Test
    public void esperaErroAoSalvarNoBanco() {
        IContratoDao contratoDaoMock = new ContratoDao();
        ContratoService service = new ContratoService(contratoDaoMock);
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
