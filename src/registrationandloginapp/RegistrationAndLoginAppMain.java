/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registrationandloginapp;

/**
 *
 * @author RC_Student_lab
 */
public class RegistrationAndLoginAppMain {
    
    private String email; //my private attributes
    private static String password;  //static attributes
    
    public String Register(String email,String password){
        this.email = email;
        RegistrationAndLoginAppMain.password = password;
        return "You have registered successfully " + email;
    }
    
    public boolean Login(String inputEmail, String inputPassword) {
        if (this.email.equals(inputEmail)&&
                RegistrationAndLoginAppMain.password.equals(inputPassword)){
            return true;
        }else{
            return false;
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
