package com.ioc.coupling;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class IoCExample {
    public static void main(String[] args){
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationIoCLooseCouplingExample.xml");

        UserManager userManagerWithDB = (UserManager) context.getBean("userManagerWithDB");
        UserManager userManagerWithWeb = (UserManager) context.getBean("userManagerWithWeb");
        UserManager userManagerWithApi = (UserManager) context.getBean("userManagerWithApi");

        System.out.println(userManagerWithDB.getUserInfo());
        System.out.println(userManagerWithWeb.getUserInfo());
        System.out.println(userManagerWithApi.getUserInfo());
    }
}

