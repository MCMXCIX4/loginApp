package com.myconstruction;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class App {

    private static final Map<String, String> users = new HashMap<>();

    static {
        users.put("admin", "1234");
        users.put("user", "abcd");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Usuario: ");
        String u = sc.nextLine();

        System.out.print("Password: ");
        String p = sc.nextLine();

        if (login(u, p)) {
            System.out.println("LOGIN CORRECTO");
        } else {
            System.out.println("LOGIN INCORRECTO");
        }

        sc.close();
    }

    // Método usado por el programa y por los tests
    static boolean login(String u, String p) {
        return users.containsKey(u) && users.get(u).equals(p);
    }
}
