package br.com.mylena.modulo24.dao;

public class ContratoDao implements IContratoDao {
    @Override
    public String salvar() {
        throw new UnsupportedOperationException("Nao funciona sem config de banco");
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
