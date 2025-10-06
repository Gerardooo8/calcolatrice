package controller;
import  java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double v1,v2,ris=0.0;
        char operazione;
        System.out.println("CALCOLATRICE");
        System.out.println("Inserisci il primo numero");
        v1 = sc.nextDouble();
        System.out.println("Inserisci l'operazione");
        operazione = sc.next().charAt(0);
        System.out.println("Inserisci il secondo numero");
        v2 = sc.nextDouble();
        calcolatrice c = new calcolatrice(v1,v2,operazione);
        switch(operazione){
            case '+':
                ris=c.somma(v1,v2);
                break;
            case '-':
                ris=c.sottrazione(v1,v2);
                break;
            case '*':
                ris=c.moltiplicazione(v1,v2);
                break;
            case '/':
                if(v2==0){
                    System.out.println("impossibile dividere per 0");
                }else{
                    ris=c.divisione(v1,v2);
                }
                break;
        }
        System.out.println(ris);
    }   
}