package com.example;

public class NewBug {
    public void insecureExec(String cmd) throws Exception {
        Runtime.getRuntime().exec("echo " + cmd);
    }
}
