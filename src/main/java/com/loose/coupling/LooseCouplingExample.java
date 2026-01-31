package com.loose.coupling;

public class LooseCouplingExample {
    public static void main(String[] args){
        UserDataProvider userDatabaseProvider = new UserDatabaseProvider();
        UserManager userManagerDB = new UserManager(userDatabaseProvider);
        System.out.println(userManagerDB.getUserInfo());

        UserDataProvider webServiceProvider = new WebServiceDataProvider();
        UserManager userManagerWithWebService = new UserManager(webServiceProvider);
        System.out.println(userManagerWithWebService.getUserInfo());

        UserDataProvider apiServiceProvider = new ApiDataProvider();
        UserManager userManagerWithAPI = new UserManager(apiServiceProvider);
        System.out.println(userManagerWithAPI.getUserInfo());
    }
}

