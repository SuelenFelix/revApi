package v2.src.main.java.com.example.api;

public class Calculator {

    // BREAKING: método removido
    // public int sum(int a, int b)

    // BREAKING: mudança de assinatura
    public double subtract(double a, double b) {
        return a - b;
    }

    // Compatível: novo método
    public int multiply(int a, int b) {
        return a * b;
    }
}
