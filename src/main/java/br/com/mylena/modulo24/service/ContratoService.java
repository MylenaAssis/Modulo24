package br.com.mylena.modulo24.service;

import br.com.mylena.modulo24.dao.IContratoDao;

public class ContratoService {

    public IContratoDao contratoDao;

    public ContratoService(IContratoDao contratoDao) {
        this.contratoDao = contratoDao;
    }

    public String salvar() {
        contratoDao.salvar();
        return "Sucesso";
    }

    public String buscar() {
        contratoDao.buscar();
        return "Sucesso";
    }

    public String excluir() {
        contratoDao.excluir();
        return "Sucesso";
    }

    public String atualizar() {
        contratoDao.atualizar();
        return "Sucesso";
    }
}
