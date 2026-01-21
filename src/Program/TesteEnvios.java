/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Program;

import java.util.Locale;
import java.util.Scanner;
import model.entities.Frete;
import model.services.FreteService;
import model.services.SedexService;
import model.services.TaxaServico;


public class TesteEnvios {

    public static void main(String[] args) {
     Locale.setDefault(Locale.US);
     Scanner leitor = new Scanner(System.in);
     
        System.out.print("Distancia do percuso: ");
        Integer distancia = leitor.nextInt();
        System.out.print("Preço por KM: ");
        Double preco = leitor.nextDouble();
        
        Frete frete = new Frete(distancia, preco);
        FreteService tx = new FreteService(preco, new SedexService());
    
        tx.processarFrete(frete);
        

        System.out.println("RESULTADO DO CÁLCULO:");
        System.out.printf("Valor Total: %.2f%n", frete.getValorTotal());
        
        leitor.close();
    }
}
      
