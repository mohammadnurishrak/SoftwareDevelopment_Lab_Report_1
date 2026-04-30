/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class Java_Operators_C251073 {
    public static void main(String[] args) {
    boolean isLoggedIn = true;
    boolean isAdmin = false;

    System.out.println("Regular user: " + (isLoggedIn && !isAdmin));
    System.out.println("Has access: " + (isLoggedIn || isAdmin));
    System.out.println("Not logged in: " + (!isLoggedIn));
  }
}
