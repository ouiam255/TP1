package com.test.presentation;




import com.test.dao.IDAO;
import com.test.metier.IMetier;

import java.io.File;
import java.lang.reflect.Method;
import java.util.Scanner;

public class Presentation2 {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(new File("C:\\Users\\HP\\Desktop\\TP1\\tp1\\src\\main\\java\\com\\test\\presentation\\config.txt"));
        String daoClassName = scanner.nextLine();


        Class<?> cDao = Class.forName(daoClassName);
        IDAO dao = (IDAO) cDao.getDeclaredConstructor().newInstance();


        String metierClassName = scanner.nextLine();
        Class<?> cMetier = Class.forName(metierClassName);
        IMetier metier = (IMetier) cMetier.getDeclaredConstructor().newInstance();

        Method setDaoMethod = cMetier.getMethod("setDao", IDAO.class);
        setDaoMethod.invoke(metier, dao);


        System.out.println("Résultats = " + metier.calcul());

        scanner.close();
    }
}