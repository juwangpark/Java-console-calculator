import java.util.Scanner;

// Additionsklasse: Fügt zwei Zahlen zusammen und gibt das Ergebnis aus
class Addition {
    // Berechnet die Summe von zwei Zahlen und gibt das Ergebnis aus
    public void add(double num1, double num2){
        double result = num1 + num2;
        System.out.println(num1 + " + " + num2 + " = " + result);
    }
}

// Subtraktionsklasse: Subtrahiert zwei Zahlen
class Subtraction {
    // Berechnet die Differenz von zwei Zahlen und gibt das Ergebnis aus
    public void subtract(double num1, double num2){
       double result = num1 - num2;
       System.out.println(num1 + " - " + num2 + " = " + result);
    }
}

// Multiplikationsklasse: Multipliziert zwei Zahlen
class Multiplication {
    // Berechnet das Produkt von zwei Zahlen und gibt das Ergebnis aus
    public void multiply(double num1, double num2){
        double result = num1 * num2;
        System.out.println(num1 + " X " + num2 + " = " + result);
    }
}

// Divisionsklasse: Dividiert zwei Zahlen
class Division {
    // Berechnet die Division von zwei Zahlen und gibt das Ergebnis aus
    // Prüft, ob durch 0 geteilt wird
    public void divide(double num1, double num2){
        if(num2 == 0){
            System.out.println("Division durch 0 ist nicht erlaubt.");
            return;
        }
        double result = num1 / num2;
        System.out.println(num1 + " / " + num2 + " = " + result);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Schleife wiederholt die Eingabe bei ungültigem Operator
        while (true){
            System.out.print("Erste Zahl eingeben: ");
            double n1 = sc.nextDouble();
            
            System.out.print("Operator eingeben (+, -, *, /): ");
            String n2 = sc.next();
            
            System.out.print("Zweite Zahl eingeben: ");
            double n3 = sc.nextDouble();
            
            switch(n2){
                case "+":
                    Addition ad = new Addition();
                    ad.add(n1, n3);
                    break;
                    
                case "-":
                    Subtraction su = new Subtraction();
                    su.subtract(n1, n3);
                    break;    
                
                case "*":
                    Multiplication mu = new Multiplication();
                    mu.multiply(n1, n3);
                    break;    
                
                case "/":
                    Division di = new Division();
                    di.divide(n1, n3);
                    break;    
                
                default:
                    // Ungültiger Operator, Schleife wiederholen
                    System.out.println("Ungültiger Operator. Bitte erneut eingeben.");
                    continue;
            }
            // Wenn Operator gültig, Schleife beenden
            break;
        }        
    }
}