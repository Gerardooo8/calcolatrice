package controller;

public class calcolatrice {
    private double num1;
    private double num2;
    private char op;
    public calcolatrice(double num1, double num2, char op) {
        this.num1 = num1;
        this.op = op;
        this.num2 = num2;
    }

    public double getNum1() {
        return num1;
    }

    public void setNum1(double num1) {
        this.num1 = num1;
    }

    public double getNum2() {
        return num2;
    }

    public void setNum2(double num2) {
        this.num2 = num2;
    }

    public char getOp() {
        return op;
    }

    public void setOp(char op) {
        this.op = op;
    }
    public double somma(double num1, double num2) {
        return num1 + num2;
    }
    public double sottrazione(double num1, double num2) {
        return num1 - num2;
    }
    public double moltiplicazione(double num1, double num2) {
        return num1 * num2;
    }
    public double divisione(double num1, double num2) {
        return num1 / num2;
    }
}
