/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.services;

import model.entities.Frete;

/**
 *
 * @author Usuario
 */
public class FreteService {
  private Double precoPorKm;
  
private TaxaServico taxa;  

    public FreteService(Double precoPorKm, TaxaServico taxa) {
        this.precoPorKm = precoPorKm;
        this.taxa = taxa;
    }
public void processarFrete(Frete frete){
double valorBasico = frete.getDistancia() * precoPorKm;
double valorTotal = taxa.calcularTaxa(valorBasico) + valorBasico;
frete.setValorTotal(valorTotal);


}

}
