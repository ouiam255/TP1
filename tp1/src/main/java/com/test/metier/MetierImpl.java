package com.test.metier;

import com.test.dao.IDAO;
import com.test.metier.IMetier;


public class MetierImpl implements IMetier {
    private IDAO dao;

    public void setDao(IDAO dao) {
        this.dao = dao;
    }

    @Override
    public double calcul() {
        return dao.getDate() * 2;
    }
}