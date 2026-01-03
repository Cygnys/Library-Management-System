package com.jts.lms;

import com.jts.lms.login.LoginService;

public class LibraryManagementSystem {
    public static void main(String[] args) {

        System.out.println("Library Management System");
        System.out.println("PLease do login for accessing menu");

        LoginService loginService = new LoginService();
        loginService.doLogin();
    }
}
