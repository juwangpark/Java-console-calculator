import java.util.Scanner;
import java.util.InputMismatchException;

// Additionsklasse: Fügt zwei Zahlen zusammen und gibt das Ergebnis aus
class Calculator {

    // Addiert zwei Zahlen und gibt das Ergebnis zurück
    public double add(double num1, double num2){
        return num1 + num2;
    }
    
    // Subtrahiert zwei Zahlen und gibt das Ergebnis zurück
    public double subtract(double num1, double num2){
       return num1 - num2;
    }
    
    // Multipliziert zwei Zahlen und gibt das Ergebnis zurück
    public double multiply(double num1, double num2){
        return num1 * num2;
    }
    
    // Dividiert zwei Zahlen und gibt das Ergebnis zurück
    // Wirft eine Ausnahme, wenn durch 0 geteilt wird
    public double divide(double num1, double num2){
        if(num2 == 0){
            throw new IllegalArgumentException("Division durch 0 ist nicht erlaubt.");
        }
        return num1 / num2;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Scanner für die Benutzereingabe
        double result; // Variable zur Speicherung des Ergebnisses der Berechnung
        Calculator calc = new Calculator(); // Instanz der Calculator-Klasse

        // Schleife wiederholt die Eingabe bei ungültigem Operator
        while (true){
            try{
                // Eingabe der ersten Zahl
                System.out.print("Erste Zahl eingeben: ");
                double num1 = sc.nextDouble();
                
                // Eingabe des Operators (+, -, *, /)
                System.out.print("Operator eingeben (+, -, *, /): ");
                String op = sc.next();
                
                // Eingabe der zweiten Zahl
                System.out.print("Zweite Zahl eingeben: ");
                double num2 = sc.nextDouble();
                
                // Berechnung basierend auf dem eingegebenen Operator
                switch(op){
                    case "+":
                        result = calc.add(num1, num2); // Addition
                        break;
                        
                    case "-":
                        result = calc.subtract(num1, num2); // Subtraktion
                        break;    
                    
                    case "*":
                        result = calc.multiply(num1, num2); // Multiplikation
                        break;    
                    
                    case "/":
                        result = calc.divide(num1, num2); // Division
                        break;
                
                    // Falls der Benutzer einen ungültigen Operator eingibt
                    default:
                        // Ungültiger Operator, Schleife wiederholen
                        System.out.println("Ungültiger Operator. Bitte erneut eingeben.");
                        continue;
                }
                
                // Ausgabe des Ergebnisses der Berechnung
                System.out.println(num1+" "+op+" "+num2+" = "+result);
                
                // Schleife beenden, wenn der Operator gültig war
                break;
            }
            
            // Ausnahmebehandlung für Division durch 0
            catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
            
            // Ausnahmebehandlung für ungültige Eingabe (nicht eine Zahl)
            catch(InputMismatchException e){
                System.out.println("Bitte geben Sie eine gültige Zahl!");
                sc.nextLine(); // Puffer wird geleert, um den Fehler zu beheben
            }
        }        
    }
}
