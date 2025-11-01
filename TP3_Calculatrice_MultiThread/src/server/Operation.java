package server;

import java.io.Serializable;

public class Operation implements Serializable {
    private double a, b;
    private char op;

    public Operation(double a, double b, char op) {
        this.a = a;
        this.b = b;
        this.op = op;
    }

    public double calculer() {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': return b != 0 ? a / b : Double.NaN;
            default: return 0;
        }
    }

    public String toString() {
        return a + " " + op + " " + b + " = " + calculer();
    }
}
