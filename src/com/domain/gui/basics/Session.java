/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.domain.gui.basics;

public class Session {
    private static int currentUserId;
    private static String currentRole;

    public static void setUser(int userId, String role) {
        currentUserId = userId;
        currentRole = role;
    }

    public static int getCurrentUserId() {
        return currentUserId;
    }

    public static String getCurrentRole() {
        return currentRole;
    }
}
