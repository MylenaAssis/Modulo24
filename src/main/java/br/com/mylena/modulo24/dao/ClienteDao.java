package br.com.mylena.modulo24.dao;

public class ClienteDao implements IClienteDao {

    public String salvar() {
        throw new UnsupportedOperationException("Nao funciona sem config de banco");
//        return "Sucesso";
    }

    @Override
    public String buscar() {
        return "Nao funciona sem config de banco";
    }

    @Override
    public String excluir() {
        return "Nao funciona sem config de banco";
    }

    @Override
    public String atualizar() {
        return "Nao funciona sem config de banco";
    }
}
