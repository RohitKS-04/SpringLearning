package com.loose.coupling;

public class ApiDataProvider implements UserDataProvider{
    @Override
    public String getUserDetails() {
        return "User details from the API";
    }
}
