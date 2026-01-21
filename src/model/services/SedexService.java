/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.services;

/**
 *
 * @author Usuario
 */
public class SedexService implements TaxaServico{

    @Override
    public Double calcularTaxa(Double valorBasico) {
        if(valorBasico<100){
            return valorBasico * 20/100;
        }else{
        return valorBasico * 10/100;
        }
    }
}
