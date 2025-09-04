/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package guessthenumbergame;
import java.util.Scanner;


/**
 *
 * @author RC_Student_lab
 */
public class GuessTheNumberGame {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int numberForGuessing = 6;
        Scanner scanner = new Scanner(System.in);
        
        while(true){
            System.out.println("Guess the number my guy(between 1 and 10)");
            int guess = scanner.nextInt();
            
            if(guess == numberForGuessing){
                System.out.println("Congratulations! You guessed it!");
                break;
            }else{
                System.out.println("Try again!");
                
            }
        }
        
    }
    
}
